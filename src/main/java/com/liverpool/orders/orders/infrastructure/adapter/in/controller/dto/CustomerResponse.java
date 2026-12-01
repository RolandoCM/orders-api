package com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto;

import java.time.Instant;
import java.util.List;

public record CustomerResponse(
        String userId,
        String firstName,
        String paternalLastName,
        String maternalLastName,
        String email,
        ShippingAddressDto shippingAddress,
        List<String> orders,
        Instant createdAt,
        Instant updatedAt) {
}