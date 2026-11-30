package com.liverpool.orders.orders.application.port.out;

import com.liverpool.orders.orders.domain.model.Item;

import java.util.List;

/**
 * Out port to external service of {@code /items}
 */
public interface ItemProviderPort {

    List<Item> findAll();
}
