package com.magicfield.backend.service;

import com.magicfield.backend.dto.CheckoutRequest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;

class OrderServiceTest {

    @Test
    void acceptsConfirmedManualBranchAndMarksItForReview() {
        AndreaniBranchService branchService = mock(AndreaniBranchService.class);
        OrderService service = new OrderService(null, null, null, null, null, branchService);
        CheckoutRequest request = manualBranchRequest();
        request.setShippingBranchId(123L);
        request.setShippingBranchName("  Punto HOP  ");
        request.setShippingBranchCode(" 6392 ");
        request.setShippingStreet(" Avenida Rivadavia ");
        request.setShippingStreetNumber(" 14290 ");
        request.setShippingCity(" Ramos Mejia ");
        request.setShippingProvince(" Buenos Aires ");
        request.setShippingPostalCode(" 1704 ");

        assertTrue(service.prepareShippingBranch(request));

        assertNull(request.getShippingBranchId());
        assertNull(request.getShippingBranchName());
        assertNull(request.getShippingBranchCode());
        assertEquals("Avenida Rivadavia", request.getShippingStreet());
        assertEquals("14290", request.getShippingStreetNumber());
        assertEquals("Ramos Mejia", request.getShippingCity());
        assertEquals("Buenos Aires", request.getShippingProvince());
        assertEquals("1704", request.getShippingPostalCode());
        verifyNoInteractions(branchService);
    }

    @Test
    void rejectsManualBranchWithoutCustomerConfirmation() {
        OrderService service = new OrderService(null, null, null, null, null, mock(AndreaniBranchService.class));
        CheckoutRequest request = manualBranchRequest();
        request.setManualBranchConfirmed(false);

        assertThrows(IllegalArgumentException.class, () -> service.prepareShippingBranch(request));
    }

    @Test
    void rejectsManualBranchMissingRequiredAddressFields() {
        OrderService service = new OrderService(null, null, null, null, null, mock(AndreaniBranchService.class));
        CheckoutRequest request = manualBranchRequest();
        request.setShippingStreetNumber(" ");

        assertThrows(IllegalArgumentException.class, () -> service.prepareShippingBranch(request));
    }

    private static CheckoutRequest manualBranchRequest() {
        CheckoutRequest request = new CheckoutRequest();
        request.setDeliveryType("ENVIO_ANDREANI");
        request.setManualShippingBranch(true);
        request.setManualBranchConfirmed(true);
        request.setShippingStreet("Avenida Rivadavia");
        request.setShippingStreetNumber("14290");
        request.setShippingCity("Ramos Mejia");
        request.setShippingProvince("Buenos Aires");
        request.setShippingPostalCode("1704");
        return request;
    }
}
