package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.document.CustomerDocument;
import com.example.demo.entity.UserEntity;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.BusinessLogic;
import com.example.demo.service.CustomerService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
public class MainController {

    private final UserRepository userRepository;
	
	@Autowired
	BusinessLogic businessLogic;
	@Autowired
	CustomerService customerService;

    MainController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
	
	@PostMapping(path="/createUser")
	public ResponseEntity<String> createUser(@RequestBody UserEntity user) {
		businessLogic.createUser(user);
		return ResponseEntity.ok("User created successfully");
		
	}
	
	@GetMapping(path = "/getAllUsers")
	public List<UserEntity> getAllUserList(){
		return businessLogic.getAllUsers();
	}
	
	@GetMapping(path = "/getUserById/{id}")
	public UserEntity getById(@PathVariable Long id) {
		return businessLogic.getById(id);
	}
	
    @Operation(summary = "Creates a new customer")
	@PostMapping(path="/addCustomer")
	public ResponseEntity<String> addCustomer(@Valid @RequestBody CustomerDocument customerDocument){
		customerService.saveCustomer(customerDocument);
		return ResponseEntity.ok("Customer registered successfully");
	}
	
    @Operation(summary = "Delete a customer.")
	@DeleteMapping(path="/deleteCustomer/{id}")
	public ResponseEntity<String> deleteCustomer(@PathVariable String id) {
		customerService.deleteCustomer(id);
		return ResponseEntity.ok("Customer deleted successfully.");
	}
	
    @Operation(summary = "Fetch all customers.")
	@GetMapping(path="/getCustomers")
	public List<CustomerDocument> getAllCustomers(){
		return customerService.getAllCustomers();
	}
	
    @Operation(summary = "Fetch customer by ID.")
	@GetMapping(path="/getCustomer/{id}")
	public Optional<CustomerDocument> getCustomerById(@PathVariable String id) {
		return customerService.getCustomerById(id);
	}
	
    @Operation(summary = "Edit customer details.")
	@PutMapping(path= "/editCustomer/{id}")
	public CustomerDocument updateCustomerDocument(@PathVariable String id,@Valid @RequestBody CustomerDocument document){
		return customerService.updateCustomer(id, document);
	}

}
