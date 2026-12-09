package com.magicfield.backend.service;

import com.magicfield.backend.dto.AndreaniBranchResponse;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

class AndreaniBranchServiceTest {

    @Test
    void returnsOnlyBranchesThatServeCustomersAndDeliverShipments() {
        RestTemplate restTemplate = new RestTemplate();
        MockRestServiceServer server = MockRestServiceServer.createServer(restTemplate);
        server.expect(requestTo("https://apis.andreani.com/v2/sucursales"))
                .andRespond(withSuccess("""
                        [
                          {
                            "id": 101,
                            "codigo": "ABC",
                            "descripcion": "Sucursal Centro",
                            "direccion": {
                              "calle": "San Martín",
                              "numero": "123",
                              "provincia": "Buenos Aires",
                              "localidad": "Morón",
                              "codigoPostal": "1708"
                            },
                            "horarioDeAtencion": "Lunes a viernes",
                            "datosAdicionales": {
                              "seHaceAtencionAlCliente": true,
                              "entregaEnvios": true
                            }
                          },
                          {
                            "id": 102,
                            "codigo": "HOP",
                            "descripcion": "CD HOP",
                            "direccion": {
                              "calle": "Zepita",
                              "numero": "3251",
                              "provincia": "Buenos Aires",
                              "localidad": "CABA",
                              "codigoPostal": "1285"
                            },
                            "datosAdicionales": {
                              "seHaceAtencionAlCliente": false,
                              "entregaEnvios": true
                            }
                          }
                        ]
                        """, MediaType.APPLICATION_JSON));

        AndreaniBranchService service = new AndreaniBranchService(restTemplate);
        List<AndreaniBranchResponse> branches = service.getCustomerPickupBranches();

        assertEquals(1, branches.size());
        assertEquals(101, branches.get(0).id());
        assertEquals("Sucursal Centro", branches.get(0).name());
        assertEquals("Morón", branches.get(0).city());
        server.verify();
    }

    @Test
    void cachesTheBranchList() {
        RestTemplate restTemplate = new RestTemplate();
        MockRestServiceServer server = MockRestServiceServer.createServer(restTemplate);
        server.expect(requestTo("https://apis.andreani.com/v2/sucursales"))
                .andRespond(withSuccess("""
                        [{
                          "id": 101,
                          "codigo": "ABC",
                          "descripcion": "Sucursal Centro",
                          "direccion": {
                            "calle": "San Martín",
                            "numero": "123",
                            "provincia": "Buenos Aires",
                            "localidad": "Morón",
                            "codigoPostal": "1708"
                          },
                          "datosAdicionales": {
                            "seHaceAtencionAlCliente": true,
                            "entregaEnvios": true
                          }
                        }]
                        """, MediaType.APPLICATION_JSON));

        AndreaniBranchService service = new AndreaniBranchService(restTemplate);

        assertEquals(service.getCustomerPickupBranches(), service.getCustomerPickupBranches());
        server.verify();
    }
}
