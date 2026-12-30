package com.example.demo.service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.document.ClaimDocument;
import com.example.demo.document.CustomerDocument;
import com.example.demo.document.PolicyDocument;
import com.example.demo.mapper.CustomerMapper;
import com.example.demo.repository.ClaimRepository;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.PolicyRepository;
import com.example.demo.response.dto.CustomerResponse;

@Component
public class CustomerService {
	@Autowired
	private CustomerRepository customerRepository;

	public CustomerResponse saveCustomer(CustomerDocument document) {
		if (customerRepository.findByEmail(document.getEmail()).isPresent()) {
			throw new RuntimeException("Customer is already available of this email.");
		}
		CustomerDocument response = customerRepository.save(document);
		return CustomerMapper.mapCustDocToCustResponse(response);
	}

	@CacheEvict(value = "customers", key = "#id")
	public void deleteCustomer(String id) {
		if (!customerRepository.existsById(id)) {
			throw new RuntimeException("Customer not found.");
		}
		customerRepository.deleteById(id);
	}

	public List<CustomerResponse> getAllCustomers() {
		List<CustomerDocument> response = customerRepository.findAll();
		return response.stream().map(CustomerMapper::mapCustDocToCustResponse).toList();
	}

	@Cacheable(value = "customers", key = "#id")
	public CustomerResponse getCustomerById(String id) {
		CustomerDocument response = customerRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Customer is not available" + id));
		return CustomerMapper.mapCustDocToCustResponse(response);
	}

	@CachePut(value = "customers", key = "#id")
	public CustomerResponse updateCustomer(@RequestBody String id, CustomerDocument document) {
		CustomerDocument customerDocument = customerRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Customer not found."));
		customerDocument.setCustomerName(document.getCustomerName());
		customerDocument.setEmail(document.getEmail());
		customerDocument.setAddress(document.getAddress());
		customerDocument.setDob(document.getDob());
		customerDocument.setMobile(document.getMobile());
		CustomerDocument response = customerRepository.save(customerDocument);
		return CustomerMapper.mapCustDocToCustResponse(response);
	}
}
