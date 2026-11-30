package com.liverpool.orders.orders.infrastructure.adapter.out.api;

import com.liverpool.orders.orders.application.port.out.ItemProviderPort;
import com.liverpool.orders.orders.domain.exception.ServiceException;
import com.liverpool.orders.orders.domain.model.Item;
import com.liverpool.orders.orders.infrastructure.adapter.out.api.dto.ItemDto;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.Arrays;
import java.util.List;

@Component
public class ApiItemsAdapter implements ItemProviderPort {

    private final RestClient restClient;

    public ApiItemsAdapter(@Qualifier("api-items-client") RestClient restClient) {
        this.restClient = restClient;
    }
    @Override
    public List<Item> findAll() {
        try {

            ItemDto[] body = restClient.get().retrieve().body(ItemDto[].class);
            if (body == null || body.length == 0) {
                return List.of();
            }
            return Arrays.stream(body).map(ApiMappers::toItemDto).toList();
        } catch (RestClientException ex) {
            throw new ServiceException("Fail to retrieve from items", ex);
        }
    }
}
