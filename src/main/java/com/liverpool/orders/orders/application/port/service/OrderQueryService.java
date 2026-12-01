package com.liverpool.orders.orders.application.port.service;

import com.liverpool.orders.orders.application.port.in.OrdersQueryUseCase;
import com.liverpool.orders.orders.application.port.out.ItemProviderPort;
import com.liverpool.orders.orders.application.port.out.OrderProviderPort;
import com.liverpool.orders.orders.domain.exception.OrderNotFoundException;
import com.liverpool.orders.orders.domain.model.Item;
import com.liverpool.orders.orders.domain.model.Order;
import com.liverpool.orders.orders.domain.model.OrderSummary;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class OrderQueryService implements OrdersQueryUseCase {
  private final OrderProviderPort orderProvider;
  private final ItemProviderPort itemProvider;

  public OrderQueryService(OrderProviderPort orderProvider, ItemProviderPort itemProvider) {
    this.orderProvider = orderProvider;
    this.itemProvider = itemProvider;
  }
  /**
   * Order aggregator: combines {@code /pedidos} with {@code /items} to build complete orders.
   *
   */
  @Override
  public List<Order> findAll() {
    return assemble(order -> true);
  }

  @Override
  public List<Order> findAllByUserId(String userId) {
    return assemble(order -> Objects.equals(userId, order.userId()));
  }

  @Override
  public Order findByOrderRef(String id) {
    return assemble(order -> Objects.equals(id, order.orderRef())).stream()
        .findFirst()
        .orElseThrow(() -> new OrderNotFoundException(id));
  }

  private List<Order> assemble(Predicate<OrderSummary> filter) {
    List<OrderSummary> summaries = orderProvider.findAll().stream().filter(filter).toList();
    if (summaries.isEmpty()) {
      return List.of();
    }
    Map<String, Item> itemById =
        itemProvider.findAll().stream()
            .collect(Collectors.toMap(Item::itemId, Function.identity(), (first, second) -> first));
    return summaries.stream().map(summary -> Order.create(summary, itemById)).toList();
  }
}
