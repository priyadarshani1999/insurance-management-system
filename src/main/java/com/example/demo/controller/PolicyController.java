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
import com.example.demo.document.PolicyDocument;
import com.example.demo.repository.PolicyRepository;
import com.example.demo.service.PolicyService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/policies")
@RequiredArgsConstructor
public class PolicyController {
	@Autowired
	PolicyService policyService;

	@Operation(description = "Creating policy for customer")
	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	@PostMapping(path = "/createPolicy")
	public ResponseEntity<String> createPolicy(@Valid @RequestBody PolicyDocument policyDocument) {
		PolicyDocument savePolicyDocument = policyService.createPolicy(policyDocument);
		return ResponseEntity.ok("Policy created successfully.");
	}

	@Operation(description = "Fetching all policies.")
	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	@GetMapping("/getAllPolicies")
	public ResponseEntity<List<PolicyDocument>> getAllPolicies() {
		List<PolicyDocument> policyDocument = policyService.getAllPolicies();
		return ResponseEntity.status(HttpStatus.OK).body(policyDocument);
	}

	@Operation(description = "Find policy by Id.")
	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	@GetMapping(path = "/getPolicyById/{id}")
	public ResponseEntity<Optional<PolicyDocument>> findPolicyById(@PathVariable String id) {
		Optional<PolicyDocument> policyDocument = policyService.getPolicyById(id);
		return ResponseEntity.status(HttpStatus.FOUND).body(policyDocument);
	}

	@Operation(description = "Find policy by customer Id")
	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	@GetMapping("/getByCustomerId/{id}")
	public ResponseEntity<List<PolicyDocument>> getByCustomerId(@PathVariable String id) {
		List<PolicyDocument> policyDocument = policyService.getByCustomerId(id);
		return ResponseEntity.status(HttpStatus.FOUND).body(policyDocument);
	}

	@Operation(description = "Find policy by Policy number.")
	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	@GetMapping("/getByPolicyNumber/{policyNumber}")
	public ResponseEntity<Optional<PolicyDocument>> getByPolicyNumber(@PathVariable String policyNumber) {
		Optional<PolicyDocument> document = policyService.getByPolicyNumber(policyNumber);
		return ResponseEntity.status(HttpStatus.FOUND).body(document);
	}

	@Operation(description = "Delete policy by Id.")
	@PreAuthorize("hasAnyRole('ADMIN')")
	@DeleteMapping("/deleteById/{id}")
	public ResponseEntity<String> deleteById(@PathVariable String id) {
		policyService.deleteById(id);
		return ResponseEntity.ok("Policy deleted successfully.");
	}

	@Operation(description = "Edit policy by policy id.")
	@PreAuthorize("hasAnyRole('ADMIN')")
	@PutMapping("/editPolicy/{id}")
	public ResponseEntity<String> updatePolicy(@PathVariable String id, @Valid @RequestBody PolicyDocument document) {
		policyService.updatePolicy(id, document);
		return ResponseEntity.ok("Policy updated successfully.");
	}

}
