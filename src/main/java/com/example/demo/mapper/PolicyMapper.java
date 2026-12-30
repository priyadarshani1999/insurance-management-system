package com.example.demo.mapper;

import com.example.demo.document.PolicyDocument;
import com.example.demo.response.dto.PolicyResponse;

public class PolicyMapper {

	public static PolicyResponse mapPolicyDocToPolicyResponse(PolicyDocument document) {
		return PolicyResponse.builder().id(document.getId()).policyNumber(document.getPolicyNumber())
				.policyType(document.getPolicyType()).premiumAmount(document.getPremiumAmount())
				.sumInsured(document.getSumInsured()).customerId(document.getCustomerId())
				.startDate(document.getStartDate()).lastDate(document.getLastDate()).status(document.getStatus())
				.build();

	}

}
