package com.example.demo.repository;

import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.document.UserDocument;

@Repository
public interface UserRepository extends MongoRepository<UserDocument, String> {
	Optional<UserDocument> findByUserName(String userName);

	boolean existsByUserName(String userName);

	boolean existsByEmail(String email);

}
