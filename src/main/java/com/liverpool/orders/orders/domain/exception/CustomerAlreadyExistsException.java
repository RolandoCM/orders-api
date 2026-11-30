package com.liverpool.orders.orders.domain.exception;

public class CustomerAlreadyExistsException extends DomainException {


    protected CustomerAlreadyExistsException(String userId) {
        super("Ya existe un cliente con userId "+ userId);
    }
}
