package com.liverpool.orders.orders.domain.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.List;

public record OrderSummary(
        String orderRef,
        String userId,
        @JsonProperty("canal")
        SalesChannel salesChannel,
        LocalDate orderStatus,
        String storeName,
        boolean marketPlace,
        boolean giftRegistry,
        List<String> items) {

    public OrderSummary {
        items = items == null ? List.of() : List.copyOf(items);
    }
}