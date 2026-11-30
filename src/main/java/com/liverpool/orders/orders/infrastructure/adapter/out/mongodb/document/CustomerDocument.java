package com.liverpool.orders.orders.infrastructure.adapter.out.mongodb.document;

import com.liverpool.orders.orders.domain.model.ShippingAddress;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Document(collection = "customers")
public record CustomerDocument(
        @Id String userId,
        String firstName,
        String lastName,
        String maternalLastName,
        @Indexed String email,
        ShippingAddressDocument shippingAddress,
        List<String> orders,
        Instant createAt,
        Instant updatedAt,
        boolean active) {
}
