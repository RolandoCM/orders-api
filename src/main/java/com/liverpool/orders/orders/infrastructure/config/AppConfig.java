package com.liverpool.orders.orders.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.time.Clock;
import java.time.Duration;

@Configuration
public class AppConfig {

    @Bean
    public Clock clock() {
        return Clock.systemUTC();
    }
    @Bean(name = "orders-api-client")
    public RestClient createOrdersApiClient(RestClient.Builder builder, ClientsConfig clientsConfig) {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(clientsConfig.ordersApi().timeout()));
        factory.setConnectTimeout(Duration.ofSeconds(clientsConfig.ordersApi().readTimeout()));

        return builder
                .baseUrl(clientsConfig.ordersApi().uri())
                .requestFactory(factory)
                .build();
    }
    @Bean(name = "items-api-client")
    public RestClient createItemsApiClient(RestClient.Builder builder, ClientsConfig clientsConfig) {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(clientsConfig.itemsApi().timeout()));
        factory.setConnectTimeout(Duration.ofSeconds(clientsConfig.itemsApi().readTimeout()));

        return builder
                .baseUrl(clientsConfig.itemsApi().uri())
                .requestFactory(factory)
                .build();
    }
}
