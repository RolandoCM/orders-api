package com.liverpool.orders.orders.infrastructure.adapter.in.controller;

import com.liverpool.orders.orders.application.port.in.OrdersQueryUseCase;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.OrderResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
  private final OrdersQueryUseCase ordersQuery;

  public OrderController(OrdersQueryUseCase ordersQuery) {
    this.ordersQuery = ordersQuery;
  }

  @GetMapping
  public List<OrderResponse> getAll() {
    return ordersQuery.findAll().stream().map(RestMapper::toResponse).toList();
  }

  @GetMapping("/{orderRef}")
  public OrderResponse getByOrderRef(@PathVariable String orderRef) {
    return RestMapper.toResponse(ordersQuery.findByOrderRef(orderRef));
  }
}
