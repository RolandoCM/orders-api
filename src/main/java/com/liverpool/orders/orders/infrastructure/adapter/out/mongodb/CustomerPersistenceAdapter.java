package com.liverpool.orders.orders.infrastructure.adapter.out.mongodb;

import com.liverpool.orders.orders.application.port.out.CustomerRepositoryPort;
import com.liverpool.orders.orders.domain.model.Customer;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class CustomerPersistenceAdapter implements CustomerRepositoryPort {

    private final CustomerMongoRepository repository;

    public CustomerPersistenceAdapter(CustomerMongoRepository repository) {
        this.repository = repository;

    }
    @Override
    public Customer save(Customer customer) {
        return CustomerDocumentMapper.toDomain(repository.save(CustomerDocumentMapper.toDocument(customer)));
    }

    @Override
    public Optional<Customer> findById(String id) {
        return repository.findById(id).map(CustomerDocumentMapper::toDomain);
    }

    @Override
    public List<Customer> findAll() {
        return repository.findAll().stream().map(CustomerDocumentMapper::toDomain).toList();
    }

    @Override
    public boolean existsById(String userId) {
        return repository.existsById(userId);
    }

    @Override
    public void deleteById(String userId){
        repository.deleteById(userId);
    }
}
