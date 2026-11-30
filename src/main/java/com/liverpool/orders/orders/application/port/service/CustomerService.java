package com.liverpool.orders.orders.application.port.service;

import com.liverpool.orders.orders.application.port.in.CustomerCommand;
import com.liverpool.orders.orders.application.port.in.ManageCustomerUseCase;
import com.liverpool.orders.orders.application.port.out.CustomerRepositoryPort;
import com.liverpool.orders.orders.application.port.out.OrderProviderPort;
import com.liverpool.orders.orders.domain.model.Customer;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.util.List;
@Service
public class CustomerService implements ManageCustomerUseCase {

    private final CustomerRepositoryPort customerRepositoryPort;
    private final OrderProviderPort orderProviderPort;
    private final Clock clock;

    public CustomerService(CustomerRepositoryPort customerRepositoryPort,OrderProviderPort orderProviderPort, Clock clock) {
        this.customerRepositoryPort = customerRepositoryPort;
        this.orderProviderPort = orderProviderPort;
        this.clock = clock;
    }
    @Override
    public Customer create(CustomerCommand customerCommand) {
        return null;
    }

    @Override
    public Customer getById(String userId) {
        return null;
    }

    @Override
    public List<Customer> getAll() {
        return List.of();
    }

    @Override
    public Customer update(String userId, CustomerCommand customerCommand) {
        return null;
    }

    @Override
    public void delete(String userId) {

    }
}
