package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Component;

import com.example.demo.document.CustomerDocument;
import com.example.demo.document.PolicyDocument;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.PolicyRepository;

@Component
public class PolicyService {
	@Autowired
	private MongoTemplate mongoTemplate;

	@Autowired
	private final PolicyRepository policyRepository = null;
	@Autowired
	private final SequenceGeneratorService sequenceGeneratorService = new SequenceGeneratorService();
	@Autowired
	private final CustomerRepository customerRepository = null;

	public PolicyDocument createPolicy(PolicyDocument policyDocument) {
		CustomerDocument customerDocument = customerRepository.findById(policyDocument.getCustomerId())
				.orElseThrow(() -> new RuntimeException("Customer not found"));
		long sequence = sequenceGeneratorService.generateSequence("policy_sequence");
		String policyNumber = String.format("POL-%d-%06d", LocalDate.now().getYear(), sequence);
		policyDocument.setPolicyNumber(policyNumber);
		policyDocument.setStatus("ACTIVE");
		PolicyDocument savePolicy = policyRepository.save(policyDocument);
		customerDocument.getPolicyNumber().add(policyNumber);
		customerRepository.save(customerDocument);
		return savePolicy;
	}

	public List<PolicyDocument> getAllPolicies() {
		if (policyRepository.findAll().isEmpty()) {
			throw new RuntimeException("Policy not found");
		}
		return policyRepository.findAll();

	}

	public Optional<PolicyDocument> getPolicyById(String id) {
		if (policyRepository.findById(id).isEmpty()) {
			throw new RuntimeException("Policy is not found.");
		}
		return policyRepository.findById(id);
	}

	public List<PolicyDocument> getByCustomerId(String id) {
		if (policyRepository.findByCustomerId(id).isEmpty()) {
			throw new RuntimeException("Policy is not found.");
		}
		return policyRepository.findByCustomerId(id);
	}

	public Optional<PolicyDocument> getByPolicyNumber(String policyNumber) {
		if (policyRepository.findByPolicyNumber(policyNumber).isEmpty()) {
			throw new RuntimeException("Policy not found.");
		}
		return policyRepository.findByPolicyNumber(policyNumber);
	}

	public void deleteById(String id) {
		/*
		 * PolicyDocument policyDocument = policyRepository.findById(id) .orElseThrow(()
		 * -> new RuntimeException("Policy not found."));
		 * 
		 * CustomerDocument customerDocument =
		 * customerRepository.findById(policyDocument.getCustomerId()) .orElseThrow(()
		 * -> new RuntimeException("Customer not found."));
		 * customerDocument.getPolicyNumber().removeIf(number ->
		 * number.equals(policyDocument.getPolicyNumber())||equals(policyDocument.getId(
		 * ))); customerRepository.save(customerDocument);
		 * policyRepository.delete(policyDocument);
		 */

		PolicyDocument policyDocument = policyRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Policy not found."));

		CustomerDocument customerDocument = customerRepository.findById(policyDocument.getCustomerId())
				.orElseThrow(() -> new RuntimeException("Customer not found."));

		System.out.println("1. BEFORE REMOVE: " + customerDocument.getPolicyNumber());
		System.out.println("2. POLICY TO REMOVE: '" + policyDocument.getPolicyNumber() + "'");

		boolean removed = customerDocument.getPolicyNumber()
				.removeIf(number -> number.equals(policyDocument.getPolicyNumber()));

		System.out.println("3. WAS IT REMOVED?: " + removed);

		CustomerDocument saved = customerRepository.save(customerDocument);
		System.out.println("4. AFTER SAVE IN DB: " + saved.getPolicyNumber());

		policyRepository.delete(policyDocument);
	}
}
