package com.example.demo.kafka.service;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

import com.example.demo.kafka.document.ProcessedClaimEvent;
import com.mongodb.DuplicateKeyException;

@Component
public class ProcessedClaimEventsService {
	private final MongoTemplate mongoTemplate;

	public ProcessedClaimEventsService(MongoTemplate mongoTemplate) {
		this.mongoTemplate = mongoTemplate;
	}

	public boolean markAsProcessed(String claimId) {
		try {
			mongoTemplate.insert(new ProcessedClaimEvent(claimId));
			return true;
		} catch (DuplicateKeyException e) {
			return false;
		}

	}

}
