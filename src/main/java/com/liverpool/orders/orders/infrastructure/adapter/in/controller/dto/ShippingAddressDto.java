package com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ShippingAddressDto(
        @NotBlank @Size(max = 120) String street,
        @NotBlank @Size(max = 20) String exteriorNumber,
        @Size(max = 20) String interiorNumber,
        @NotBlank @Size(max = 80) String neighborhood,
        @NotBlank @Size(max = 80) String city,
        @NotBlank @Size(max = 60) String state,
        @NotBlank @Pattern(regexp = "\\d{5}", message = "debe tener 5 dígitos")
        String zipCode,
        @NotBlank @Size(max = 60) String country,
        @Size(max = 250) String references) {
}