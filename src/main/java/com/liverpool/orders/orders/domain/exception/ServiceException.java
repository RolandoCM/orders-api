package com.liverpool.orders.orders.domain.exception;

public class ServiceException  extends DomainException {

    protected ServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
