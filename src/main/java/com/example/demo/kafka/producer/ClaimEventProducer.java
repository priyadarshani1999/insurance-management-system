package com.example.demo.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.demo.kafka.events.ClaimCreatedEvent;

@Service
public class ClaimEventProducer {
	private final KafkaTemplate<String, ClaimCreatedEvent> kafkaTemplate;

	public ClaimEventProducer(KafkaTemplate<String, ClaimCreatedEvent> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}

	public void publichClaimCreatedEvent(ClaimCreatedEvent claimCreatedEvent) {
		kafkaTemplate.send("claim-events", claimCreatedEvent.getClaimId(), claimCreatedEvent);
	}
}
