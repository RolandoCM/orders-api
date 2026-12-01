package com.liverpool.orders.orders;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

/**
 * Principal class
 */
@SpringBootApplication
@ConfigurationPropertiesScan
public class OrdersApiApplication {

  public static void main(String[] args) {
    SpringApplication.run(OrdersApiApplication.class, args);
  }
}
