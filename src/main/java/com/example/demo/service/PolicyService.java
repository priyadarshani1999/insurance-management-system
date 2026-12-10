package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.data.repository.query.FluentQuery.FetchableFluentQuery;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.demo.controller.PolicyController;
import com.example.demo.document.CustomerDocument;
import com.example.demo.document.PolicyDocument;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.PolicyRepository;

@Component
public class PolicyService {

	private PolicyController policyController;
	@Autowired
	private MongoTemplate mongoTemplate;
	@Autowired
	private PolicyRepository policyRepository;
	@Autowired
	private SequenceGeneratorService sequenceGeneratorService;
	@Autowired
	private CustomerRepository customerRepository;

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
		PolicyDocument policyDocument = policyRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Policy not found."));
		CustomerDocument customerDocument = customerRepository.findById(policyDocument.getCustomerId())
				.orElseThrow(() -> new RuntimeException("Customer not found."));
		customerDocument.getPolicyNumber()
				.removeIf(number -> number.equals(policyDocument.getPolicyNumber()) || equals(policyDocument.getId()));
		customerRepository.save(customerDocument);
		policyRepository.delete(policyDocument);
	}

	public PolicyDocument updatePolicy(@RequestBody String id, PolicyDocument policyDocument) {
		PolicyDocument document = policyRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Policy not found."));
		document.setPolicyType(policyDocument.getPolicyType());
		document.setCustomerId(policyDocument.getCustomerId());
		document.setPremiumAmount(policyDocument.getPremiumAmount());
		document.setSumInsured(policyDocument.getSumInsured());
		document.setStartDate(policyDocument.getStartDate());
		document.setLastDate(policyDocument.getLastDate());
		return policyRepository.save(document);
	}
}