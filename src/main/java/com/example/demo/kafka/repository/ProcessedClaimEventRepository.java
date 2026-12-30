package com.example.demo.kafka.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.kafka.document.ProcessedClaimEvent;

@Repository
public interface ProcessedClaimEventRepository extends MongoRepository<ProcessedClaimEvent, String> {

}
