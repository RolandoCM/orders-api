package com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto;

import java.time.LocalDate;
import java.util.List;

public record OrderResponse(
    String orderRef,
    String userId,
    String channel,
    LocalDate statusOrder,
    String storeName,
    boolean marketPlace,
    boolean giftRegistry,
    List<ItemResponse> items) {}
