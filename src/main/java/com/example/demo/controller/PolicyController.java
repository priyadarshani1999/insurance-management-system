package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.document.PolicyDocument;
import com.example.demo.service.PolicyService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/policies")
@RequiredArgsConstructor
public class PolicyController {
	@Autowired
	PolicyService policyService;
	
	@PostMapping(path = "/createPolicy")
	public ResponseEntity<PolicyDocument> createPolicy(@Valid @RequestBody PolicyDocument policyDocument){
		PolicyDocument savePolicyDocument=policyService.createPolicy(policyDocument);
		return ResponseEntity.status(HttpStatus.CREATED).body(savePolicyDocument);
	}

}
