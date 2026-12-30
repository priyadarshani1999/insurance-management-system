package com.example.demo.kafka.events;

public class ClaimCreatedEvent {
	private String claimId;
	private String customerId;
	private String policyNumber;
	private String status;

	public ClaimCreatedEvent() {

	}

	public ClaimCreatedEvent(String claimId, String customerId, String policyNumber, String status) {
		this.claimId = claimId;
		this.customerId = customerId;
		this.policyNumber = policyNumber;
		this.status = status;
	}

	public String getClaimId() {
		return claimId;
	}

	public String getCustomerId() {
		return customerId;
	}

	public String getPolicyNumber() {
		return policyNumber;
	}

	public String getStatus() {
		return status;
	}

	public void setClaimId(String claimId) {
		this.claimId = claimId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
