package com.magicfield.backend.service;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.magicfield.backend.dto.AndreaniBranchResponse;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class AndreaniBranchService {

    private static final String BRANCHES_URL = "https://apis.andreani.com/v2/sucursales";
    private static final long CACHE_TTL_SECONDS = 6 * 60 * 60;

    private final RestTemplate restTemplate;
    private volatile CachedBranches cachedBranches;

    public AndreaniBranchService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<AndreaniBranchResponse> getCustomerPickupBranches() {
        CachedBranches cache = cachedBranches;
        if (cache != null && cache.expiresAt().isAfter(Instant.now())) {
            return cache.branches();
        }

        synchronized (this) {
            cache = cachedBranches;
            if (cache != null && cache.expiresAt().isAfter(Instant.now())) {
                return cache.branches();
            }

            ResponseEntity<List<AndreaniBranchRecord>> response = restTemplate.exchange(
                    BRANCHES_URL,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<>() { }
            );
            List<AndreaniBranchRecord> records = response.getBody();
            if (records == null) {
                throw new IllegalStateException("Andreani devolvió un catálogo de sucursales vacío");
            }

            List<AndreaniBranchResponse> branches = records.stream()
                    .filter(AndreaniBranchService::isCustomerPickupBranch)
                    .map(AndreaniBranchService::toResponse)
                    .sorted(Comparator.comparing(AndreaniBranchResponse::city,
                                    Comparator.nullsFirst(String.CASE_INSENSITIVE_ORDER))
                            .thenComparing(AndreaniBranchResponse::name,
                                    Comparator.nullsFirst(String.CASE_INSENSITIVE_ORDER)))
                    .toList();
            if (branches.isEmpty()) {
                throw new IllegalStateException("Andreani no devolvió sucursales habilitadas para retiro");
            }

            cachedBranches = new CachedBranches(
                    Instant.now().plusSeconds(CACHE_TTL_SECONDS),
                    branches
            );
            return branches;
        }
    }

    public Optional<AndreaniBranchResponse> findCustomerPickupBranch(long id) {
        return getCustomerPickupBranches().stream()
                .filter(branch -> branch.id() == id)
                .findFirst();
    }

    private static boolean isCustomerPickupBranch(AndreaniBranchRecord branch) {
        return branch.datosAdicionales() != null
                && Boolean.TRUE.equals(branch.datosAdicionales().seHaceAtencionAlCliente())
                && Boolean.TRUE.equals(branch.datosAdicionales().entregaEnvios())
                && branch.direccion() != null
                && StringUtils.hasText(branch.codigo())
                && StringUtils.hasText(branch.descripcion())
                && StringUtils.hasText(branch.direccion().calle())
                && StringUtils.hasText(branch.direccion().localidad())
                && StringUtils.hasText(branch.direccion().provincia())
                && StringUtils.hasText(branch.direccion().codigoPostal());
    }

    private static AndreaniBranchResponse toResponse(AndreaniBranchRecord branch) {
        AndreaniAddress address = branch.direccion();
        return new AndreaniBranchResponse(
                branch.id(),
                branch.codigo(),
                branch.descripcion(),
                address.calle(),
                address.numero(),
                address.localidad(),
                address.provincia(),
                address.codigoPostal(),
                branch.horarioDeAtencion()
        );
    }

    private record CachedBranches(Instant expiresAt, List<AndreaniBranchResponse> branches) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    private record AndreaniBranchRecord(
            long id,
            String codigo,
            String descripcion,
            AndreaniAddress direccion,
            String horarioDeAtencion,
            AndreaniBranchData datosAdicionales
    ) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    private record AndreaniAddress(
            String calle,
            String numero,
            String provincia,
            String localidad,
            String codigoPostal
    ) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    private record AndreaniBranchData(
            Boolean seHaceAtencionAlCliente,
            Boolean entregaEnvios
    ) {
    }

}
