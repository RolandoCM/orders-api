package com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto;

public record ItemResponse(
    String itemId, String skuId, String displayName, int quantity, String deliveryStatus) {}
