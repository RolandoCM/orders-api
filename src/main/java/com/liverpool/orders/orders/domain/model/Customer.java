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
                       Instant createdAt,
                       Instant updatedAt) {

    public Customer withProfile(String newFistName, String newLastName, String newMaternalLastName, String newEmail,
                                Instant now) {
        return new Customer(userId, newFistName, newLastName, newMaternalLastName, newEmail,
                shippingAddress, orders, createdAt, now);
    }

    public Customer withOrders(List<String> orderRefs, Instant now) {
        return new Customer(userId, firstName, lastName, maternalLastName,
                email, shippingAddress, orderRefs, createdAt, now);
    }
    public Customer withShippingAddress(ShippingAddress address, Instant now) {
        return new Customer(userId, firstName, lastName, maternalLastName,
                email, address, orders, createdAt, now);
    }

}
