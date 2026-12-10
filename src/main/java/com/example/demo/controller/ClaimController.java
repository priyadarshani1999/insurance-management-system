package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.document.ClaimDocument;
import com.example.demo.enums.ClaimStatus;
import com.example.demo.request.dto.ClaimRequest;
import com.example.demo.request.dto.ClaimResponse;
import com.example.demo.request.dto.ClaimStatusRequest;
import com.example.demo.service.ClaimService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/claims")
public class ClaimController {
	@Autowired
	ClaimService claimService;

	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	@PostMapping("/createClaim")
	public ResponseEntity<ClaimResponse> createClaim(@RequestBody @Valid ClaimRequest claimRequest) {
		ClaimResponse response = claimService.createClaim(claimRequest);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	@GetMapping("/{id}")
	public ResponseEntity<ClaimResponse> getByClaimId(@PathVariable String id) {
		return ResponseEntity.ok(claimService.getClaimById(id));
	}

	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	@GetMapping
	public ResponseEntity<Page<ClaimResponse>> getAllClaims(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		return ResponseEntity.ok(claimService.getAllClaims(page, size));
	}

	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	@GetMapping("/getByCustomerId/{customerId}")
	public ResponseEntity<List<ClaimDocument>> getByCustomerId(@PathVariable @Valid String customerId) {
		return ResponseEntity.ok(claimService.findByCustomerId(customerId));
	}

	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	@GetMapping("/getByClaimStatus/{status}")
	public ResponseEntity<List<ClaimDocument>> getByClaimstatus(@PathVariable ClaimStatus status) {
		return ResponseEntity.ok(claimService.findByClaimStatus(status));
	}

	@PreAuthorize("hasAnyRole('ADMIN')")
	@PutMapping("/updateStatus/{id}")
	public ResponseEntity<ClaimDocument> updateStatus(@PathVariable String id,
			@RequestBody ClaimStatusRequest request) {
		return ResponseEntity.ok(claimService.updateStatus(id, request.getStatus()));
	}

	@PreAuthorize("hasAnyRole('ADMIN')")
	@DeleteMapping("/deleteClaim/{id}")
	public ResponseEntity<Void> deleteClaim(@PathVariable String id) {
		claimService.deleteClaim(id);
		return ResponseEntity.noContent().build();
	}

}
