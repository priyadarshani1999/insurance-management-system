package com.example.demo.service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.document.CustomerDocument;
import com.example.demo.repository.CustomerRepository;

@Component
public class CustomerService {
	@Autowired
	private CustomerRepository customerRepository;

	public CustomerDocument saveCustomer(CustomerDocument document) {
		if (customerRepository.findByEmail(document.getEmail()).isPresent()) {
			throw new RuntimeException("Customer is already available of this email.");
		}
		return customerRepository.save(document);
	}

	public void deleteCustomer(String id) {
		customerRepository.deleteById(id);
	}

	public List<CustomerDocument> getAllCustomers() {
		return customerRepository.findAll();
	}

	public Optional<CustomerDocument> getCustomerById(String id) {
		// return customerRepository.findById(id).orElseThrow(()->new
		// NoSuchElementException("Customer of this ID is not present"+id));
		if (!customerRepository.findById(id).isPresent()) {
			throw new RuntimeException("Customer is not available" + id);
		}
		return customerRepository.findById(id);

	}

	public List<CustomerDocument> updateCustomer(@RequestBody CustomerDocument document) {
		List<CustomerDocument> customerDocumentList = customerRepository.findAll();
		for (CustomerDocument customerDocument : customerDocumentList) {
			customerDocument.setCustomerName(document.getCustomerName());
			customerDocument.setEmail(document.getEmail());
			customerDocument.setPolicyNumber(document.getPolicyNumber());
			customerDocument.setPolicyType(document.getPolicyType());
			customerDocument.setPremiumAmount(document.getPremiumAmount());
			customerDocumentList.add(customerDocument);
		}
		return customerDocumentList;
	}

}
