package com.example.demo.kafka.events;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.kafka.support.Acknowledgment;
import com.example.demo.kafka.service.ProcessedClaimEventsService;

@Component
public class ClaimEventConsumer {
	private final ProcessedClaimEventsService processedClaimEventsService;

	public ClaimEventConsumer(ProcessedClaimEventsService processedClaimEventsService) {
		this.processedClaimEventsService = processedClaimEventsService;

	}

	@KafkaListener(topics = "claim-events", groupId = "claim-consumer-group")
	public void consumeClaimEvent(ClaimCreatedEvent event, Acknowledgment acknowledgement) {
		boolean firstTime = processedClaimEventsService.markAsProcessed(event.getClaimId());
		if (!firstTime) {
			System.out.println("Duplicate claim event ignored:" + event.getClaimId());
			acknowledgement.acknowledge();
			return;
		}
		System.out.println("Claim event recieved!");
		System.out.println("Claim ID:" + event.getClaimId());
		System.out.println("Customer ID:" + event.getCustomerId());
		System.out.println("Policy Number:" + event.getPolicyNumber());
		System.out.println("Status:" + event.getStatus());
		acknowledgement.acknowledge();
	}

}
