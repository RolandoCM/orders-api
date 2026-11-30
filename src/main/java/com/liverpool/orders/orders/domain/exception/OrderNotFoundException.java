package com.liverpool.orders.orders.domain.exception;

public class OrderNotFoundException extends DomainException {

    protected OrderNotFoundException(String orderRef) {
        super("No existe un pedido con orderRef "+ orderRef);
    }
}
