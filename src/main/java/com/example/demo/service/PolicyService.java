package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import com.example.demo.mapper.PolicyMapper;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.PolicyRepository;
import com.example.demo.response.dto.PolicyResponse;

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
	private static final Logger LOG = LoggerFactory.getLogger(PolicyService.class);

	public PolicyResponse createPolicy(PolicyDocument policyDocument) {
		CustomerDocument customerDocument = customerRepository.findById(policyDocument.getCustomerId())
				.orElseThrow(() -> new RuntimeException("Customer not found"));
		LOG.info("Customer validated with ID{}", customerDocument.getId());
		// Creating custom policy number
		long sequence = sequenceGeneratorService.generateSequence("policy_sequence");
		String policyNumber = String.format("POL-%d-%06d", LocalDate.now().getYear(), sequence);
		policyDocument.setPolicyNumber(policyNumber);
		policyDocument.setStatus("ACTIVE");
		PolicyDocument savePolicy = policyRepository.save(policyDocument);
		customerDocument.getPolicyNumber().add(policyNumber);
		customerRepository.save(customerDocument);
		LOG.info("Policy created succeessfully.");
		return PolicyMapper.mapPolicyDocToPolicyResponse(savePolicy);
	}

	public List<PolicyResponse> getAllPolicies() {
		if (policyRepository.findAll().isEmpty()) {
			LOG.error("Policies are empty.");
			throw new RuntimeException("Policy not found");
		}
		List<PolicyDocument> response = policyRepository.findAll();
		return response.stream().map(PolicyMapper::mapPolicyDocToPolicyResponse).toList();
	}

	public Optional<PolicyResponse> getPolicyById(String id) {
		if (!policyRepository.existsById(id)) {
			LOG.error("Policy not found.");
			throw new RuntimeException("Policy is not found.");
		}
		Optional<PolicyDocument> response = policyRepository.findById(id);
		return response.map(PolicyMapper::mapPolicyDocToPolicyResponse);
	}

	public List<PolicyResponse> getByCustomerId(String id) {
		if (policyRepository.findByCustomerId(id).isEmpty()) {
			throw new RuntimeException("Policy is not found.");
		}
		List<PolicyDocument> response = policyRepository.findByCustomerId(id);
		return response.stream().map(PolicyMapper::mapPolicyDocToPolicyResponse).toList();
	}

	public Optional<PolicyResponse> getByPolicyNumber(String policyNumber) {
		if (policyRepository.findByPolicyNumber(policyNumber).isEmpty()) {
			throw new RuntimeException("Policy not found.");
		}
		Optional<PolicyDocument> response = policyRepository.findByPolicyNumber(policyNumber);
		return response.map(PolicyMapper::mapPolicyDocToPolicyResponse);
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

	public PolicyResponse updatePolicy(@RequestBody String id, PolicyDocument policyDocument) {
		PolicyDocument document = policyRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Policy not found."));
		LOG.debug("Policy details debugging one by one.");
		document.setPolicyType(policyDocument.getPolicyType());
		document.setCustomerId(policyDocument.getCustomerId());
		document.setPremiumAmount(policyDocument.getPremiumAmount());
		document.setSumInsured(policyDocument.getSumInsured());
		document.setStartDate(policyDocument.getStartDate());
		document.setLastDate(policyDocument.getLastDate());
		PolicyDocument response = policyRepository.save(document);
		LOG.info("Policy updated successfully for ID:{}", policyDocument.getCustomerId());
		return PolicyMapper.mapPolicyDocToPolicyResponse(response);
	}
}