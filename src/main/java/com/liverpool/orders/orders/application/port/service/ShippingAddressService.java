package com.liverpool.orders.orders.application.port.service;

import com.liverpool.orders.orders.application.port.in.ManageShippingAddressUseCase;
import com.liverpool.orders.orders.application.port.out.CustomerRepositoryPort;
import com.liverpool.orders.orders.domain.exception.CustomerNotFoundException;
import com.liverpool.orders.orders.domain.exception.ShippingAddressNotFoundException;
import com.liverpool.orders.orders.domain.model.Customer;
import com.liverpool.orders.orders.domain.model.ShippingAddress;
import java.time.Clock;
import org.springframework.stereotype.Service;
/**
 * Shipping address use cases. The address is embedded in the customer document, so every change
 * saves the whole customer and updates its {@code updatedAt}.
 */
@Service
public class ShippingAddressService implements ManageShippingAddressUseCase {
  private final CustomerRepositoryPort customerRepository;
  private final Clock clock;

  public ShippingAddressService(CustomerRepositoryPort customerRepository, Clock clock) {
    this.customerRepository = customerRepository;
    this.clock = clock;
  }

  @Override
  public ShippingAddress get(String userId) {
    ShippingAddress address = findCustomer(userId).shippingAddress();
    if (address == null) {
      throw new ShippingAddressNotFoundException(userId);
    }
    return address;
  }

  @Override
  public ShippingAddress save(String userId, ShippingAddress shippingAddress) {
    Customer customer = findCustomer(userId).withShippingAddress(shippingAddress, clock.instant());
    return customerRepository.save(customer).shippingAddress();
  }

  @Override
  public void delete(String userId) {
    Customer customer = findCustomer(userId);
    if (customer.shippingAddress() == null) {
      throw new ShippingAddressNotFoundException(userId);
    }
    customerRepository.save(customer.withShippingAddress(null, clock.instant()));
  }

  private Customer findCustomer(String userId) {
    return customerRepository
        .findById(userId)
        .orElseThrow(() -> new CustomerNotFoundException(userId));
  }
}
