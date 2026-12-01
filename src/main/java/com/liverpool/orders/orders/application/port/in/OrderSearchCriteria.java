package com.liverpool.orders.orders.application.port.in;

public record OrderSearchCriteria(
        String orderRef,
        String orderStatus,
        String storeName,
        String itemName,
        int limit) {
}
