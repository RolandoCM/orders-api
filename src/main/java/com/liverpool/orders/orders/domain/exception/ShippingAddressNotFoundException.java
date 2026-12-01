package com.liverpool.orders.orders.domain.exception;

public class ShippingAddressNotFoundException extends DomainException {
  public ShippingAddressNotFoundException(String userId) {
    super("El cliente " + userId + " no tiene dirección registrada");
  }
}
