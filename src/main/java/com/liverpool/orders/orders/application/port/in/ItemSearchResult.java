package com.liverpool.orders.orders.application.port.in;

import com.liverpool.orders.orders.domain.model.Item;

public record ItemSearchResult(String orderRef, String userId, Item item, int score) {
}
