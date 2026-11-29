package com.liverpool.orders.orders.domain.model;

public record ShippingAddress(String street,
                              String exteriorNumber,
                              String interiorNumber,
                              String neighborhood,
                              String city,
                              String state,
                              String zipCode,
                              String country,
                              String references) {
}
