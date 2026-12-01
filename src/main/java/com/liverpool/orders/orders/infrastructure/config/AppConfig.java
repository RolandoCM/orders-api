package com.liverpool.orders.orders.infrastructure.config;

import java.time.Clock;

import com.liverpool.orders.orders.domain.search.FuzzyMatcher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration
public class AppConfig {

  @Bean
  public FuzzyMatcher fuzzyMatcher() {
    return new FuzzyMatcher();
  }

  @Bean
  public Clock clock() {
    return Clock.systemUTC();
  }

  @Bean(name = "orders-api-client")
  public RestClient createOrdersApiClient(RestClient.Builder builder, ClientsConfig clientsConfig) {
    SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
    factory.setConnectTimeout((int) clientsConfig.ordersApi().timeout().toMillis());
    factory.setConnectTimeout((int) clientsConfig.ordersApi().readTimeout().toMillis());

    return builder.baseUrl(clientsConfig.ordersApi().uri()).requestFactory(factory).build();
  }

  @Bean(name = "items-api-client")
  public RestClient createItemsApiClient(RestClient.Builder builder, ClientsConfig clientsConfig) {
    SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
    factory.setConnectTimeout((int) clientsConfig.itemsApi().timeout().toMillis());
    factory.setConnectTimeout((int) clientsConfig.itemsApi().readTimeout().toMillis());

    return builder.baseUrl(clientsConfig.itemsApi().uri()).requestFactory(factory).build();
  }
}
