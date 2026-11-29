package com.liverpool.orders.orders.domain.model;

public record Item(
        String itemId,
        String skuId,
        String displayName,
        int quantity,
        String deliveryStatus
) {
}
