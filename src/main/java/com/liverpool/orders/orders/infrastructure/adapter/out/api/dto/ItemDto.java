package com.liverpool.orders.orders.infrastructure.adapter.out.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ItemDto(
        String id,
        String itemId,
        String skuId,
        int quantity,
        String displayName,
        String deliveryStatus) {
}
