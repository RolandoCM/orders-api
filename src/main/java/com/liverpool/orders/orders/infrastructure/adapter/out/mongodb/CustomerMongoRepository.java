package com.liverpool.orders.orders.infrastructure.adapter.out.mongodb;


import com.liverpool.orders.orders.infrastructure.adapter.out.mongodb.document.CustomerDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CustomerMongoRepository extends MongoRepository<CustomerDocument, String> {
}
