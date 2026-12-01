package com.liverpool.orders.orders.application.port.service;

import com.liverpool.orders.orders.application.port.in.CustomerCommand;
import com.liverpool.orders.orders.application.port.in.ManageCustomerUseCase;
import com.liverpool.orders.orders.application.port.out.CustomerRepositoryPort;
import com.liverpool.orders.orders.application.port.out.OrderProviderPort;
import com.liverpool.orders.orders.domain.exception.CustomerAlreadyExistsException;
import com.liverpool.orders.orders.domain.exception.CustomerNotFoundException;
import com.liverpool.orders.orders.domain.model.Customer;
import com.liverpool.orders.orders.domain.model.OrderSummary;
import java.time.Clock;
import java.time.Instant;
import java.util.List;
import org.springframework.stereotype.Service;
/**
 * Customer use cases. Besides the CRUD, it keeps each customer's {@code orders} in sync with
 * {@code /pedidos}: they are filled on create and refreshed on every update.
 */
@Service
public class CustomerService implements ManageCustomerUseCase {

  private final CustomerRepositoryPort customerRepositoryPort;
  private final OrderProviderPort orderProviderPort;
  private final Clock clock;

  public CustomerService(
      CustomerRepositoryPort customerRepositoryPort,
      OrderProviderPort orderProviderPort,
      Clock clock) {
    this.customerRepositoryPort = customerRepositoryPort;
    this.orderProviderPort = orderProviderPort;
    this.clock = clock;
  }

  @Override
  public Customer create(CustomerCommand customerCommand) {
    if (customerRepositoryPort.existsById(customerCommand.userId())) {
      throw new CustomerAlreadyExistsException(customerCommand.userId());
    }
    Instant now = clock.instant();
    Customer customer =
        new Customer(
            customerCommand.userId(),
            customerCommand.firstName(),
            customerCommand.lastName(),
            customerCommand.maternalLastName(),
            customerCommand.email(),
            customerCommand.shippingAddress(),
            findOrdersRefs(customerCommand.userId()),
            now,
            now);
    return customerRepositoryPort.save(customer);
  }

  @Override
  public Customer getById(String userId) {
    return customerRepositoryPort
        .findById(userId)
        .orElseThrow(() -> new CustomerNotFoundException(userId));
  }

  @Override
  public List<Customer> getAll() {
    return customerRepositoryPort.findAll();
  }

  @Override
  public Customer update(String userId, CustomerCommand command) {
    Customer current = getById(userId);
    Instant now = clock.instant();
    Customer updated =
        current.withProfile(
            command.firstName(),
            command.lastName(),
            command.maternalLastName(),
            command.email(),
            now);
    if (command.shippingAddress() != null) {
      updated = updated.withShippingAddress(command.shippingAddress(), now);
    }
    return customerRepositoryPort.save(updated.withOrders(findOrdersRefs(userId), now));
  }

  @Override
  public void delete(String userId) {
    if (!customerRepositoryPort.existsById(userId)) {
      throw new CustomerNotFoundException(userId);
    }
    customerRepositoryPort.deleteById(userId);
  }

  /** get the {@code orderRef} from the pedidos api adapter */
  private List<String> findOrdersRefs(String userId) {
    return orderProviderPort.findAll().stream()
        .filter(order -> userId.equals(order.userId()))
        .map(OrderSummary::orderRef)
        .distinct()
        .toList();
  }
}
