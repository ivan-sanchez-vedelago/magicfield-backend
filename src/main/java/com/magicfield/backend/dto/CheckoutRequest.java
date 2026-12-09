package com.magicfield.backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class CheckoutRequest {

    @NotBlank(message = "El nombre es obligatorio")
    private String customerName;

    @NotBlank(message = "El apellido es obligatorio")
    private String customerLastName;

    @NotBlank(message = "El teléfono es obligatorio")
    private String customerPhone;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email no tiene un formato válido")
    private String customerEmail;

    private String userId; // ID del usuario si está logueado, null si no

    @NotBlank(message = "El tipo de entrega es obligatorio")
    private String deliveryType; // RETIRO_RAMOS, RETIRO_FRANCISCO, ENVIO_DOMICILIO, ENVIO_ANDREANI
    private String customerDni;
    private boolean manualShippingBranch;
    private boolean manualBranchConfirmed;
    private Long shippingBranchId;
    private String shippingBranchCode;
    private String shippingBranchName;
    private String shippingStreet;
    private String shippingStreetNumber;
    private String shippingFloor;
    private String shippingApartment;
    private String shippingCity;
    private String shippingProvince;
    private String shippingPostalCode;
    private String paymentMethod; // TRANSFERENCIA, EFECTIVO

    @NotNull(message = "Los items del pedido son obligatorios")
    @NotEmpty(message = "El pedido debe tener al menos un item")
    private List<CheckoutItemRequest> items;

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerLastName() { return customerLastName; }
    public void setCustomerLastName(String customerLastName) { this.customerLastName = customerLastName; }

    public String getCustomerPhone() { return customerPhone; }
    public void setCustomerPhone(String customerPhone) { this.customerPhone = customerPhone; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getDeliveryType() { return deliveryType; }
    public void setDeliveryType(String deliveryType) { this.deliveryType = deliveryType; }

    public String getCustomerDni() { return customerDni; }
    public void setCustomerDni(String customerDni) { this.customerDni = customerDni; }

    public boolean isManualShippingBranch() { return manualShippingBranch; }
    public void setManualShippingBranch(boolean manualShippingBranch) { this.manualShippingBranch = manualShippingBranch; }

    public boolean isManualBranchConfirmed() { return manualBranchConfirmed; }
    public void setManualBranchConfirmed(boolean manualBranchConfirmed) { this.manualBranchConfirmed = manualBranchConfirmed; }

    public Long getShippingBranchId() { return shippingBranchId; }
    public void setShippingBranchId(Long shippingBranchId) { this.shippingBranchId = shippingBranchId; }

    public String getShippingBranchCode() { return shippingBranchCode; }
    public void setShippingBranchCode(String shippingBranchCode) { this.shippingBranchCode = shippingBranchCode; }

    public String getShippingBranchName() { return shippingBranchName; }
    public void setShippingBranchName(String shippingBranchName) { this.shippingBranchName = shippingBranchName; }

    public String getShippingStreet() { return shippingStreet; }
    public void setShippingStreet(String shippingStreet) { this.shippingStreet = shippingStreet; }

    public String getShippingStreetNumber() { return shippingStreetNumber; }
    public void setShippingStreetNumber(String shippingStreetNumber) { this.shippingStreetNumber = shippingStreetNumber; }

    public String getShippingFloor() { return shippingFloor; }
    public void setShippingFloor(String shippingFloor) { this.shippingFloor = shippingFloor; }

    public String getShippingApartment() { return shippingApartment; }
    public void setShippingApartment(String shippingApartment) { this.shippingApartment = shippingApartment; }

    public String getShippingCity() { return shippingCity; }
    public void setShippingCity(String shippingCity) { this.shippingCity = shippingCity; }

    public String getShippingProvince() { return shippingProvince; }
    public void setShippingProvince(String shippingProvince) { this.shippingProvince = shippingProvince; }

    public String getShippingPostalCode() { return shippingPostalCode; }
    public void setShippingPostalCode(String shippingPostalCode) { this.shippingPostalCode = shippingPostalCode; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public List<CheckoutItemRequest> getItems() { return items; }
    public void setItems(List<CheckoutItemRequest> items) { this.items = items; }
}
