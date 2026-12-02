package com.example.demo.service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.demo.entity.UserEntity;
import com.example.demo.exception.UserNotFoundException;
import com.example.demo.repository.UserRepository;
@Component
public class BusinessLogic {
	@Autowired
	UserRepository userRepository;
	
	public UserEntity createUser(UserEntity user) {
		Optional<UserEntity> existingUser=userRepository.findByName(user.getName());
		if(existingUser.isPresent()) {
			throw new RuntimeException("user already exist with this id:"+user.getName());
			
		}
		return userRepository.save(user);
		
	}
	
	public List<UserEntity> getAllUsers() {
		
		return userRepository.findAll();
	}
	
	public UserEntity getById(Long id) {
		
		return userRepository.findById(id).orElseThrow(()-> new NoSuchElementException("user not found with id:"+id));		
	}

}
