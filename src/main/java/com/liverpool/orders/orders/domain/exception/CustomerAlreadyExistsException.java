package com.liverpool.orders.orders.domain.exception;

public class CustomerAlreadyExistsException extends DomainException {


    public CustomerAlreadyExistsException(String userId) {
        super("Ya existe un cliente con userId "+ userId);
    }
}
