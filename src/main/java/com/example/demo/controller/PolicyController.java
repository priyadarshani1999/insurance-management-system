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
import com.example.demo.response.dto.PolicyResponse;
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
	public ResponseEntity<PolicyResponse> createPolicy(@Valid @RequestBody PolicyDocument policyDocument) {
		return ResponseEntity.status(HttpStatus.CREATED).body(policyService.createPolicy(policyDocument));
	}

	@Operation(description = "Fetching all policies.")
	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	@GetMapping("/getAllPolicies")
	public ResponseEntity<List<PolicyResponse>> getAllPolicies() {
		return ResponseEntity.status(HttpStatus.OK).body(policyService.getAllPolicies());
	}

	@Operation(description = "Find policy by Id.")
	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	@GetMapping(path = "/getPolicyById/{id}")
	public ResponseEntity<Optional<PolicyResponse>> findPolicyById(@PathVariable("id") String id) {
		return ResponseEntity.ok(policyService.getPolicyById(id));
	}

	@Operation(description = "Find policy by customer Id")
	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	@GetMapping("/getByCustomerId/{id}")
	public ResponseEntity<List<PolicyResponse>> getByCustomerId(@PathVariable String id) {
		return ResponseEntity.status(HttpStatus.FOUND).body(policyService.getByCustomerId(id));
	}

	@Operation(description = "Find policy by Policy number.")
	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	@GetMapping("/getByPolicyNumber/{policyNumber}")
	public ResponseEntity<Optional<PolicyResponse>> getByPolicyNumber(@PathVariable String policyNumber) {
		return ResponseEntity.status(HttpStatus.FOUND).body(policyService.getByPolicyNumber(policyNumber));
	}

	@Operation(description = "Delete policy by Id.")
	@PreAuthorize("hasAnyRole('ADMIN')")
	@DeleteMapping("/deleteById/{id}")
	public ResponseEntity<String> deleteById(@PathVariable String id) {
		policyService.deleteById(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}

	@Operation(description = "Edit policy by policy id.")
	@PreAuthorize("hasAnyRole('ADMIN')")
	@PutMapping("/editPolicy/{id}")
	public ResponseEntity<PolicyResponse> updatePolicy(@PathVariable String id,
			@Valid @RequestBody PolicyDocument document) {
		return ResponseEntity.status(HttpStatus.OK).body(policyService.updatePolicy(id, document));
	}

}
