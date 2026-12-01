package com.liverpool.orders.orders.infrastructure.adapter.in.controller;

import com.liverpool.orders.orders.application.port.in.CustomerCommand;
import com.liverpool.orders.orders.application.port.in.ItemSearchResult;
import com.liverpool.orders.orders.domain.model.Customer;
import com.liverpool.orders.orders.domain.model.Item;
import com.liverpool.orders.orders.domain.model.Order;
import com.liverpool.orders.orders.domain.model.ShippingAddress;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.CreateCustomerRequest;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.CustomerResponse;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.ItemResponse;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.ItemSearchResponse;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.OrderResponse;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.ShippingAddressDto;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.UpdateCustomerRequest;

public final class RestMapper {

  private RestMapper() {}

  public static CustomerCommand toCommand(CreateCustomerRequest request) {
    return new CustomerCommand(
        request.userId().trim(),
        request.firstName(),
        request.lastName(),
        request.maternalLastName(),
        request.email(),
        toDomain(request.shippingAddress()));
  }

  public static CustomerCommand toCommand(String userId, UpdateCustomerRequest request) {
    return new CustomerCommand(
        userId,
        request.firstName(),
        request.lastName(),
        request.maternalLastName(),
        request.email(),
        toDomain(request.shippingAddress()));
  }

  public static ShippingAddress toDomain(ShippingAddressDto dto) {
    if (dto == null) {
      return null;
    }
    return new ShippingAddress(
        dto.street(),
        dto.exteriorNumber(),
        dto.interiorNumber(),
        dto.neighborhood(),
        dto.city(),
        dto.state(),
        dto.zipCode(),
        dto.country(),
        dto.references());
  }

  public static ShippingAddressDto toDto(ShippingAddress address) {
    if (address == null) {
      return null;
    }
    return new ShippingAddressDto(
        address.street(),
        address.exteriorNumber(),
        address.interiorNumber(),
        address.neighborhood(),
        address.city(),
        address.state(),
        address.zipCode(),
        address.country(),
        address.references());
  }

  public static CustomerResponse toResponse(Customer customer) {
    return new CustomerResponse(
        customer.userId(),
        customer.firstName(),
        customer.lastName(),
        customer.maternalLastName(),
        customer.email(),
        toDto(customer.shippingAddress()),
        customer.orders(),
        customer.createdAt(),
        customer.updatedAt());
  }

  public static OrderResponse toResponse(Order order) {
    return new OrderResponse(
        order.orderRef(),
        order.userId(),
        order.channel().name(),
        order.statusOrder(),
        order.storeName(),
        order.marketPlace(),
        order.giftRegistry(),
        order.items().stream().map(RestMapper::toResponse).toList());
  }

  public static ItemSearchResponse toResponse(ItemSearchResult result) {
    Item item = result.item();
    return new ItemSearchResponse(
        result.orderRef(),
        result.userId(),
        item.itemId(),
        item.skuId(),
        item.displayName(),
        item.quantity(),
        item.deliveryStatus());
  }

  private static ItemResponse toResponse(Item item) {
    return new ItemResponse(
        item.itemId(), item.skuId(), item.displayName(), item.quantity(), item.deliveryStatus());
  }
}
