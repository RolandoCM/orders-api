package com.liverpool.orders.orders.infrastructure.adapter.out.api;

import com.liverpool.orders.orders.application.port.out.OrderProviderPort;
import com.liverpool.orders.orders.domain.exception.ServiceException;
import com.liverpool.orders.orders.domain.model.OrderSummary;
import com.liverpool.orders.orders.infrastructure.adapter.out.api.dto.PedidoDto;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
/** Output adapter that reads every order from the external {@code /pedidos} service. */
@Component
public class ApiOrderAdapter implements OrderProviderPort {
  private final RestClient restClient;

  public ApiOrderAdapter(@Qualifier("orders-api-client") RestClient restClient) {
    this.restClient = restClient;
  }

  @Override
  public List<OrderSummary> findAll() {
    try {
      PedidoDto[] body = restClient.get().retrieve().body(PedidoDto[].class);
      if (body == null || body.length == 0) {
        return List.of();
      }
      return Arrays.stream(body).map(ApiMappers::toOrderSummary).toList();
    } catch (RestClientException ex) {
      throw new ServiceException("Fail retrieve from pedidos", ex);
    }
  }
}
