package com.liverpool.orders.orders.application.port.in;

import com.liverpool.orders.orders.domain.model.ShippingAddress;

public record CustomerCommand(String userId,
                              String firstName,
                              String lastName,
                              String maternalLastName,
                              String email,
                              ShippingAddress shippingAddress) {
}
