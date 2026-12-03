package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.demo.document.CustomerDocument;

public interface CustomerRepository extends MongoRepository<CustomerDocument, String> {
	Optional<CustomerDocument> findByEmail(String email);


}
