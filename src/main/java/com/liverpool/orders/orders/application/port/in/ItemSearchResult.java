package com.liverpool.orders.orders.application.port.in;

import com.liverpool.orders.orders.domain.model.Item;
/**
 * A product found by the search, with the order it belongs to.
 *
 * @param score relevance from {@code FuzzyMatcher}; <b>lower is better</b>
 */
public record ItemSearchResult(String orderRef, String userId, Item item, Integer score) {
    public ItemSearchResult(String orderRef, String userId, Item item) {
        this(orderRef, userId, item, null);
    }
}
