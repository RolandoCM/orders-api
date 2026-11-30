package com.liverpool.orders.orders.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public record Order(
        String orderRef,
        String userId,
        SalesChannel channel,
        LocalDate statusOrder,
        boolean marketPlace,
        boolean giftRegistry,
        List<Item> items,
        String storeName

) {

    public static Order create(OrderSummary orderSummary, Map<String, Item> itemsById) {
        List<Item> items = new ArrayList<>();
        for (String itemId : orderSummary.items()) {
            var item = itemsById.get(itemId);
            if (item != null) {
                items.add(item);
            } else {
                throw new RuntimeException("Invalid id");
            }
        }
        return new Order(orderSummary.orderRef(), orderSummary.userId(),
                orderSummary.salesChannel(), orderSummary.orderStatus(),
                orderSummary.marketPlace(), orderSummary.giftRegistry(),
                items,
                orderSummary.storeName());
    }
}
