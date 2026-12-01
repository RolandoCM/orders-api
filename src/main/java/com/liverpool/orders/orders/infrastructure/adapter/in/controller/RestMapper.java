package com.liverpool.orders.orders.infrastructure.adapter.in.controller;

import com.liverpool.orders.orders.application.port.in.CustomerCommand;
import com.liverpool.orders.orders.domain.model.Customer;
import com.liverpool.orders.orders.domain.model.ShippingAddress;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.CreateCustomerRequest;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.CustomerResponse;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.ShippingAddressDto;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.UpdateCustomerRequest;

public final class RestMapper {

  private RestMapper() {}

  /**
   * Convierte una petición de alta en comando.
   *
   * @param request petición
   * @return comando
   */
  public static CustomerCommand toCommand(CreateCustomerRequest request) {
    return new CustomerCommand(
        request.userId().trim(),
        request.firstName(),
        request.paternalLastName(),
        request.maternalLastName(),
        request.email(),
        toDomain(request.shippingAddress()));
  }

  /**
   * Convierte una petición de actualización en comando.
   *
   * @param userId identificador tomado de la URL
   * @param request petición
   * @return comando
   */
  public static CustomerCommand toCommand(String userId, UpdateCustomerRequest request) {
    return new CustomerCommand(
        userId,
        request.firstName(),
        request.paternalLastName(),
        request.maternalLastName(),
        request.email(),
        toDomain(request.shippingAddress()));
  }

  /**
   * Convierte una dirección REST a dominio.
   *
   * @param dto dirección REST (puede ser {@code null})
   * @return dirección de dominio o {@code null}
   */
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

  /**
   * Convierte una dirección de dominio a REST.
   *
   * @param address dirección de dominio (puede ser {@code null})
   * @return dirección REST o {@code null}
   */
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

  /**
   * Convierte un cliente de dominio a respuesta.
   *
   * @param customer cliente
   * @return respuesta REST
   */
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
}
