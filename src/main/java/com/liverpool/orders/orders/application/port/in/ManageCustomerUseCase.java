package com.liverpool.orders.orders.application.port.in;

import com.liverpool.orders.orders.domain.model.Customer;

import java.util.List;

/**
 * In Port for customer CRUD
 */
public interface ManageCustomerUseCase {

    Customer create(CustomerCommand customerCommand);
    Customer getById(String userId);
    List<Customer> getAll();
    Customer update(String userId, CustomerCommand customerCommand);
    void delete(String userId);

}
