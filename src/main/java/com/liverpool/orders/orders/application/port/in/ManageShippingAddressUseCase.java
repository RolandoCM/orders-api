package com.liverpool.orders.orders.application.port.in;

import com.liverpool.orders.orders.domain.model.ShippingAddress;

public interface ManageShippingAddressUseCase {
  ShippingAddress get(String userId);

  ShippingAddress save(String userId, ShippingAddress shippingAddress);

  void delete(String userId);
}
