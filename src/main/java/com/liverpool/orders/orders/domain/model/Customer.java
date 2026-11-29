package com.liverpool.orders.orders.domain.model;

import java.time.Instant;
import java.util.List;

public record Customer(String userId,
                       String firstName,
                       String lastName,
                       String maternalLastName,
                       String email,
                       ShippingAddress shippingAddress,
                       List<String> orders,
                       Instant createAt,
                       Instant updatedAt,
                       boolean active) {
}
