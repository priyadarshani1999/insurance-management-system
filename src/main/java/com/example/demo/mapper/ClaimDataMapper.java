package com.example.demo.mapper;

import com.example.demo.document.ClaimDocument;
import com.example.demo.request.dto.ClaimResponse;

public class ClaimDataMapper {
	public static ClaimResponse mapClaimDocumentToClaimResponse(ClaimDocument document) {
		return ClaimResponse.builder().claimNumber(document.getClaimNumber()).customerId(document.getCustomerId())
				.policyId(document.getPolicyId()).claimAmount(document.getClaimAmount())
				.incidentDate(document.getIncidentDate()).description(document.getDescription())
				.status(document.getStatus()).createdAt(document.getCreatedAt()).build();
	}

}
