package com.liverpool.orders.orders.domain.exception;

public class ServiceException  extends DomainException {

    public ServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
