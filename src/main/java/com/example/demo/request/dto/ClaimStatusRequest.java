package com.example.demo.request.dto;

import com.example.demo.enums.ClaimStatus;

import lombok.Data;

@Data
public class ClaimStatusRequest {
	private ClaimStatus status;

}
