/*
 * package com.example.demo.kafka.config;
 * 
 * import org.apache.kafka.clients.admin.NewTopic; import
 * org.apache.kafka.common.TopicPartition; import
 * org.springframework.context.annotation.Bean; import
 * org.springframework.context.annotation.Configuration; import
 * org.springframework.kafka.config.TopicBuilder; import
 * org.springframework.kafka.core.KafkaTemplate; import
 * org.springframework.kafka.listener.DeadLetterPublishingRecoverer; import
 * org.springframework.kafka.listener.DefaultErrorHandler; import
 * org.springframework.util.backoff.FixedBackOff;
 * 
 * import com.example.demo.kafka.events.ClaimCreatedEvent;
 * 
 * @Configuration public class KafkaConsumerConfig {
 * 
 * @Bean public DefaultErrorHandler errorHandler(KafkaTemplate<String,
 * ClaimCreatedEvent> kafkaTemplate) { DeadLetterPublishingRecoverer recoverer =
 * new DeadLetterPublishingRecoverer(kafkaTemplate, (record, exception) -> new
 * TopicPartition(record.topic() + ".DLT", 0)); return new
 * DefaultErrorHandler(recoverer, new FixedBackOff(1000L, 3L)); }
 * 
 * @Bean public NewTopic claimEventsDltTopic() { return
 * TopicBuilder.name("claim-events.DLT").partitions(1).replicas(1).build(); }
 * 
 * }
 */