package com.liverpool.orders.orders.infrastructure.adapter.out.mongodb.document;

import java.time.Instant;
import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "customers")
public record CustomerDocument(
    @Id String userId,
    String firstName,
    String lastName,
    String maternalLastName,
    @Indexed String email,
    ShippingAddressDocument shippingAddress,
    List<String> orders,
    Instant createdAt,
    Instant updatedAt) {}
