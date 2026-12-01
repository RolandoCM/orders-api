package com.liverpool.orders.orders.infrastructure.adapter.out.api;

import com.liverpool.orders.orders.domain.model.Item;
import com.liverpool.orders.orders.domain.model.OrderSummary;
import com.liverpool.orders.orders.domain.model.SalesChannel;
import com.liverpool.orders.orders.infrastructure.adapter.out.api.dto.ItemDto;
import com.liverpool.orders.orders.infrastructure.adapter.out.api.dto.PedidoDto;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Date;

public final class ApiMappers {
    private ApiMappers() {}

    public static OrderSummary toOrderSummary(PedidoDto dto) {
        return new OrderSummary(
                dto.orderRef(),
                dto.userId(),
                SalesChannel.fromValue(dto.canal()),
                parseDate(dto.orderStatus()),
                dto.storeName(),
                dto.marketPlace(),
                dto.giftRegistry(),
                dto.items());
    }
    public static Item toItemDto(ItemDto dto) {
        return new Item(
                dto.itemId(),
                dto.skuId(),
                dto.displayName(),
                dto.quantity(),
                dto.deliveryStatus()
        );
    }
    private static LocalDate parseDate(String date) {
        if(date == null || date.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(date);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

}
