package com.liverpool.orders.orders.application.port.out;


import com.liverpool.orders.orders.domain.model.Customer;

import java.util.List;
import java.util.Optional;

/**
 * Out Port: handles the customer persistency and data access
 */
public interface CustomerRepositoryPort {
    Customer save(Customer customer);
    Optional<Customer> findById(String userId);
    List<Customer> findAll();
    boolean existsById(String userId);
    void deleteById(String userId);
}
