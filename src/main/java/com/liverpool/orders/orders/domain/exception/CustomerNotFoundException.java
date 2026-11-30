package com.liverpool.orders.orders.domain.exception;

public class CustomerNotFoundException extends DomainException {

    public CustomerNotFoundException(String userId) {
        super("No existe un cliente con userId "+ userId);
    }
}
