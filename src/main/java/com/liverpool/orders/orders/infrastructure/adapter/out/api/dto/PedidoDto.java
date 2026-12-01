package com.liverpool.orders.orders.infrastructure.adapter.out.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record PedidoDto(
        String id,
        String orderRef,
        String userId,
        String canal,
        String orderStatus,
        Boolean marketPlace,
        Boolean giftRegistry,
        List<String> items,
        String storeName) {
}

