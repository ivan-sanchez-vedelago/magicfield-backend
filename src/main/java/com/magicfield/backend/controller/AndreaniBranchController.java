package com.magicfield.backend.controller;

import com.magicfield.backend.dto.AndreaniBranchResponse;
import com.magicfield.backend.service.AndreaniBranchService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClientException;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/delivery/andreani")
public class AndreaniBranchController {

    private static final Logger log = LoggerFactory.getLogger(AndreaniBranchController.class);

    private final AndreaniBranchService andreaniBranchService;

    public AndreaniBranchController(AndreaniBranchService andreaniBranchService) {
        this.andreaniBranchService = andreaniBranchService;
    }

    @GetMapping("/branches")
    public ResponseEntity<List<AndreaniBranchResponse>> listBranches() {
        return ResponseEntity.ok()
                .header("Cache-Control", "public, max-age=3600, stale-while-revalidate=86400")
                .body(andreaniBranchService.getCustomerPickupBranches());
    }

    @ExceptionHandler({RestClientException.class, IllegalStateException.class})
    public ResponseEntity<Map<String, String>> handleAndreaniUnavailable(Exception exception) {
        log.error("No se pudo obtener el catálogo de sucursales de Andreani", exception);
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                .body(Map.of("error", "No se pudo cargar el catálogo de sucursales"));
    }
}
