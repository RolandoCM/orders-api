package com.liverpool.orders.orders.application.port.service;

import com.liverpool.orders.orders.application.port.in.CustomerCommand;
import com.liverpool.orders.orders.application.port.in.ManageCustomerUseCase;
import com.liverpool.orders.orders.domain.model.Customer;

import java.util.List;

public class CustomerService implements ManageCustomerUseCase {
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
