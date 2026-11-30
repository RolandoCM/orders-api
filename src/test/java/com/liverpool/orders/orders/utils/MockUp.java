package com.liverpool.orders.orders.utils;

import com.liverpool.orders.orders.domain.model.Item;
import com.liverpool.orders.orders.domain.model.OrderSummary;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class MockUp {
    private final static String ITEMS_PATH = "/mocks/responses/items.json";
    private final static String ORDERS_PATH = "/mocks/responses/orders.json";
    private MockUp() {
    }
    public static List<OrderSummary> loadOrders(ObjectMapper mapper) throws IOException {
        return JsonReader.readList(ORDERS_PATH, OrderSummary.class, mapper);
    }
    public static Map<String, Item> itemsById(ObjectMapper mapper) throws IOException {
        return JsonReader.readList(ITEMS_PATH, Item.class, mapper).stream()
                .collect(Collectors.toMap(Item::itemId, Function.identity()));
    }
}
