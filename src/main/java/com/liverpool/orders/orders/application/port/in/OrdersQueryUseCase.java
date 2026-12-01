package com.liverpool.orders.orders.application.port.in;

import com.liverpool.orders.orders.domain.model.Order;
import java.util.List;

public interface OrdersQueryUseCase {

  List<Order> findAll();

  List<Order> findAllByUserId(String userId);

  Order findByOrderRef(String id);
}
