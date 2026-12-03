package com.example.demo.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.demo.document.CustomerDocument;
import com.example.demo.document.PolicyDocument;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.PolicyRepository;

@Component
public class PolicyService {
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

}
