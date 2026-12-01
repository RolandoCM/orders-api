package com.liverpool.orders.orders.domain.exception;

public class OrderNotFoundException extends DomainException {

  public OrderNotFoundException(String orderRef) {
    super("No existe un pedido con orderRef " + orderRef);
  }
}
