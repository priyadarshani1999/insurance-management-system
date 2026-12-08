package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.authservice.AuthService;
import com.example.demo.document.UserDocument;
import com.example.demo.request.dto.LoginRequest;
import com.example.demo.request.dto.LoginResponse;
import com.example.demo.request.dto.RegisterRequest;
import com.example.demo.response.dto.RegisterResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
	@Autowired
	AuthService authService;

	@PostMapping("/register")
	public ResponseEntity<RegisterResponse> registerRequest(@RequestBody @Valid RegisterRequest registerRequest) {
		UserDocument userDocumen = authService.register(registerRequest);
		RegisterResponse registerResponse = RegisterResponse.builder().id(userDocumen.getId())
				.userName(userDocumen.getUserName()).email(userDocumen.getEmail()).roles(userDocumen.getRoles())
				.enabled(userDocumen.isEnabled()).build();
		return ResponseEntity.status(HttpStatus.CREATED).body(registerResponse);
	}

	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
		LoginResponse loginResponse = authService.login(loginRequest);
		return ResponseEntity.ok(loginResponse);
	}

}
