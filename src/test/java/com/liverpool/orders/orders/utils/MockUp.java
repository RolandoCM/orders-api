package com.liverpool.orders.orders.utils;

import com.liverpool.orders.orders.domain.model.Item;
import com.liverpool.orders.orders.domain.model.OrderSummary;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import tools.jackson.databind.ObjectMapper;

public final class MockUp {
  private static final String ITEMS_PATH = "/mocks/responses/items.json";
  private static final String ORDERS_PATH = "/mocks/responses/orders.json";

  private MockUp() {}

  public static List<OrderSummary> loadOrders(ObjectMapper mapper) throws IOException {
    return JsonReader.readList(ORDERS_PATH, OrderSummary.class, mapper);
  }

  public static Map<String, Item> itemsById(ObjectMapper mapper) throws IOException {
    return JsonReader.readList(ITEMS_PATH, Item.class, mapper).stream()
        .collect(Collectors.toMap(Item::itemId, Function.identity()));
  }
}
