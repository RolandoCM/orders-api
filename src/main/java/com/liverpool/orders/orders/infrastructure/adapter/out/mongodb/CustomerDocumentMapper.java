package com.liverpool.orders.orders.infrastructure.adapter.out.mongodb;

import com.liverpool.orders.orders.domain.model.Customer;
import com.liverpool.orders.orders.domain.model.ShippingAddress;
import com.liverpool.orders.orders.infrastructure.adapter.out.mongodb.document.CustomerDocument;
import com.liverpool.orders.orders.infrastructure.adapter.out.mongodb.document.ShippingAddressDocument;

final class CustomerDocumentMapper {
  private CustomerDocumentMapper() {}

  static CustomerDocument toDocument(Customer customer) {
    return new CustomerDocument(
        customer.userId(),
        customer.firstName(),
        customer.lastName(),
        customer.maternalLastName(),
        customer.email(),
        toDocument(customer.shippingAddress()),
        customer.orders(),
        customer.createdAt(),
        customer.updatedAt());
  }

  static Customer toDomain(CustomerDocument customerDocument) {
    return new Customer(
        customerDocument.userId(),
        customerDocument.firstName(),
        customerDocument.lastName(),
        customerDocument.maternalLastName(),
        customerDocument.email(),
        toDomain(customerDocument.shippingAddress()),
        customerDocument.orders(),
        customerDocument.createdAt(),
        customerDocument.updatedAt());
  }

  private static ShippingAddress toDomain(ShippingAddressDocument sad) {
    if (sad == null) {
      return null;
    }
    return new ShippingAddress(
        sad.street(),
        sad.exteriorNumber(),
        sad.interiorNumber(),
        sad.neighborhood(),
        sad.city(),
        sad.state(),
        sad.zipCode(),
        sad.country(),
        sad.references());
  }

  private static ShippingAddressDocument toDocument(ShippingAddress sa) {
    if (sa == null) {
      return null;
    }
    return new ShippingAddressDocument(
        sa.street(),
        sa.exteriorNumber(),
        sa.interiorNumber(),
        sa.neighborhood(),
        sa.city(),
        sa.state(),
        sa.zipCode(),
        sa.country(),
        sa.references());
  }
}
