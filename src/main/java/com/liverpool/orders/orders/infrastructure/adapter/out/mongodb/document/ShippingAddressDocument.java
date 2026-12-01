package com.liverpool.orders.orders.infrastructure.adapter.out.mongodb.document;

public record ShippingAddressDocument(
        String street,
        String exteriorNumber,
        String interiorNumber,
        String neighborhood,
        String city,
        String state,
        String zipCode,
        String country,
        String references) {
}
