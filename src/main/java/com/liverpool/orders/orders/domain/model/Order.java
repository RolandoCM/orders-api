package com.liverpool.orders.orders.domain.model;

import java.time.LocalDate;
import java.util.List;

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
}
