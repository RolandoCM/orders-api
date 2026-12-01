package com.liverpool.orders.orders.application.port.in;

import com.liverpool.orders.orders.domain.model.ShippingAddress;
/**
 * Input port for a customer's shipping address. Every method throws {@code
 * CustomerNotFoundException} when the customer does not exist.
 */
public interface ManageShippingAddressUseCase {
  ShippingAddress get(String userId);

  ShippingAddress save(String userId, ShippingAddress shippingAddress);

  void delete(String userId);
}
