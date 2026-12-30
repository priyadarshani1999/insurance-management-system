package com.example.demo.kafka.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "processed_claim_events")
public class ProcessedClaimEvent {
	@Id
	private String claimId;

	public ProcessedClaimEvent() {

	}

	public ProcessedClaimEvent(String claimId) {
		this.claimId = claimId;
	}

	public String getClaimId() {
		return claimId;
	}

	public void setClaimId(String claimId) {
		this.claimId = claimId;
	}
}
