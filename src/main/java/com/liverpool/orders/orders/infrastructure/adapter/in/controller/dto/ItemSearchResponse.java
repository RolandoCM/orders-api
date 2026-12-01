package com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto;

public record ItemSearchResponse(
    String orderRef,
    String userId,
    String itemId,
    String skuId,
    String displayName,
    int quantity,
    String deliveryStatus) {}
