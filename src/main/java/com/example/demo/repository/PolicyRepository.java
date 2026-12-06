package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.document.PolicyDocument;

@Repository
public interface PolicyRepository extends MongoRepository<PolicyDocument, String> {
	List<PolicyDocument> findByCustomerId(String customerId);

	Optional<PolicyDocument> findByPolicyNumber(String policyNumber);
}
