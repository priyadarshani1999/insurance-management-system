package com.example.demo.controller;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.document.CustomerDocument;
import com.example.demo.response.dto.CustomerResponse;
import com.example.demo.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

	@Autowired
	CustomerService customerService;

	@Operation(summary = "Creates a new customer")
	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	@PostMapping(path = "/addCustomer")
	public ResponseEntity<CustomerResponse> addCustomer(@Valid @RequestBody CustomerDocument customerDocument) {
		return ResponseEntity.status(HttpStatus.CREATED).body(customerService.saveCustomer(customerDocument));
	}

	@Operation(summary = "Delete a customer.")
	@PreAuthorize("hasAnyRole('ADMIN')")
	@DeleteMapping(path = "/deleteCustomer/{id}")
	public ResponseEntity<String> deleteCustomer(@PathVariable String id) {
		customerService.deleteCustomer(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}

	@Operation(summary = "Fetch all customers.")
	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	@GetMapping(path = "/getCustomers")
	public ResponseEntity<List<CustomerResponse>> getAllCustomers() {
		return ResponseEntity.status(HttpStatus.OK).body(customerService.getAllCustomers());
	}

	@Operation(summary = "Fetch customer by ID.")
	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	@GetMapping(path = "/getCustomer/{id}")
	public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable String id) {
		return ResponseEntity.status(HttpStatus.FOUND).body(customerService.getCustomerById(id));
	}

	@Operation(summary = "Edit customer details.")
	@PreAuthorize("hasAnyRole('ADMIN')")
	@PutMapping(path = "/editCustomer/{id}")
	public ResponseEntity<CustomerResponse> updateCustomer(@PathVariable String id,
			@Valid @RequestBody CustomerDocument document) {
		return ResponseEntity.status(HttpStatus.OK).body(customerService.updateCustomer(id, document));
	}

}
