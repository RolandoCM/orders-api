package com.liverpool.orders.orders.application.port.out;

import com.liverpool.orders.orders.domain.model.OrderSummary;

import java.util.List;

/**
 * Out port to external API /pedidos
 */
public interface OrderProviderPort {

    List<OrderSummary> findAll();
}
