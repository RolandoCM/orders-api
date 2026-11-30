package com.liverpool.orders.orders.infrastructure.adapter.out.api;

import com.liverpool.orders.orders.application.port.out.OrderProviderPort;
import com.liverpool.orders.orders.domain.model.OrderSummary;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;


@Component
public class ApiOrderAdapter implements OrderProviderPort {
    private final RestClient restClient;

    public ApiOrderAdapter(@Qualifier("orders-api-client") RestClient restClient) {
        this.restClient = restClient;
    }
    @Override
    public List<OrderSummary> findAll() {
        return List.of();
    }
}
