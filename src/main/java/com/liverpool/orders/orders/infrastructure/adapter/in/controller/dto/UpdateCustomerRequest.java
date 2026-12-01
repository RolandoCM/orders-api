package com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateCustomerRequest(
        @NotBlank @Size(max = 80) String firstName,
        @NotBlank @Size(max = 80) String paternalLastName,
        @Size(max = 80) String maternalLastName,
        @NotBlank @Email @Size(max = 120) String email,
        @Valid ShippingAddressDto shippingAddress) {
}