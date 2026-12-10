package com.example.demo.request.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import com.example.demo.enums.ClaimStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ClaimResponse {
	private String claimNumber;
	private String customerId;
	private String policyId;
	private BigDecimal claimAmount;
	private LocalDate incidentDate;
	private String description;
	private ClaimStatus status;
	private LocalDateTime createdAt;
}
