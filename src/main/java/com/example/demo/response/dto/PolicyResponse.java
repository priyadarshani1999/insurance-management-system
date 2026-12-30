package com.example.demo.response.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PolicyResponse {
	private String id;
	private String policyNumber;
	private String policyType;
	private double premiumAmount;
	private BigDecimal sumInsured;
	private String customerId;
	private LocalDate startDate;
	private LocalDate lastDate;
	private String status;

}
