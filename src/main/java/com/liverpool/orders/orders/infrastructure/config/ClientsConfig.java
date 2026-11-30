package com.liverpool.orders.orders.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.connectors")
public record ClientsConfig(ConnectorProperties ordersApi,
                            ConnectorProperties itemsApi) {

    public record ConnectorProperties(String alias, int timeout, String uri, int readTimeout){}
}
