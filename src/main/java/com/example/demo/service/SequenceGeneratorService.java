package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Component;

import com.example.demo.document.DatabaseSequence;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class SequenceGeneratorService {
	@Autowired
	private final MongoTemplate mongoTemplate = null;

	public long generateSequence(String sequenceName) {
		DatabaseSequence databaseSequence = mongoTemplate.findAndModify(
				Query.query(Criteria.where("_id").is(sequenceName)), new Update().inc("sequence", 1),
				FindAndModifyOptions.options().returnNew(true).upsert(true), DatabaseSequence.class);
		return databaseSequence.getSequence();
	}

}
