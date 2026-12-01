package com.liverpool.orders.orders.infrastructure.adapter.in.controller;

import com.liverpool.orders.orders.application.port.in.OrderSearchCriteria;
import com.liverpool.orders.orders.application.port.in.SearchOrdersUseCase;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.ItemSearchResponse;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.OrderResponse;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/search")
public class SearchController {

  private final SearchOrdersUseCase searchOrders;

  public SearchController(SearchOrdersUseCase searchOrders) {
    this.searchOrders = searchOrders;
  }

  @GetMapping("/orders")
  public List<OrderResponse> searchOrders(
      @RequestParam(required = false) String orderRef,
      @RequestParam(required = false) String orderStatus,
      @RequestParam(required = false) String storeName,
      @RequestParam(required = false) String item,
      @RequestParam(defaultValue = "20") int limit) {
    OrderSearchCriteria criteria =
        new OrderSearchCriteria(orderRef, orderStatus, storeName, item, limit);
    return searchOrders.searchOrders(criteria).stream().map(RestMapper::toResponse).toList();
  }

  @GetMapping("/items")
  public List<ItemSearchResponse> searchItems(
      @RequestParam("query") String query, @RequestParam(defaultValue = "10") int limit) {
    return searchOrders.searchItems(query, limit).stream().map(RestMapper::toResponse).toList();
  }
}
