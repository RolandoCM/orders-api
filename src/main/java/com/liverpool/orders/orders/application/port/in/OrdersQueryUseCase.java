package com.liverpool.orders.orders.application.port.in;

import com.liverpool.orders.orders.domain.model.Order;
import java.util.List;
/** Input port to read orders, already assembled with their products. */
public interface OrdersQueryUseCase {

  List<Order> findAll();

  List<Order> findAllByUserId(String userId);

  Order findByOrderRef(String id);
}
