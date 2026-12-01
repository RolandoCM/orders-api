package com.liverpool.orders.orders.infrastructure.config;

import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.connectors")
public record ClientsConfig(ConnectorProperties ordersApi, ConnectorProperties itemsApi) {

  public record ConnectorProperties(
      String alias, String uri, Duration timeout, Duration readTimeout) {}
}
