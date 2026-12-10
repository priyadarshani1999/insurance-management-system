package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.document.ClaimDocument;
import java.util.List;
import com.example.demo.enums.ClaimStatus;
import com.example.demo.request.dto.ClaimResponse;


@Repository
public interface ClaimRepository extends MongoRepository<ClaimDocument, String> {
	Optional<ClaimDocument> findByClaimNumber(String claimNumber);

	List<ClaimDocument> findByCustomerId(String customerId);

	List<ClaimDocument> findByPolicyId(String policyId);
	
	List<ClaimDocument> findByStatus(ClaimStatus status);

}
