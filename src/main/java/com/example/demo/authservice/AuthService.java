package com.example.demo.authservice;

import java.util.Set;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import com.example.demo.document.UserDocument;
import com.example.demo.repository.UserRepository;
import com.example.demo.request.dto.LoginRequest;
import com.example.demo.request.dto.LoginResponse;
import com.example.demo.request.dto.RegisterRequest;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AuthService {
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;

	public UserDocument register(RegisterRequest registerRequest) {
		if (userRepository.existsByUserName(registerRequest.getUserName())) {
			throw new RuntimeException("Username already exists.");
		}
		if (userRepository.existsByEmail(registerRequest.getEmail())) {
			throw new RuntimeException("Email already exists.");
		}
		UserDocument userDocument = UserDocument.builder().userName(registerRequest.getUserName())
				.email(registerRequest.getEmail()).password(passwordEncoder.encode(registerRequest.getPassword()))
				.roles(Set.of("ROLE_USER")).enabled(true).build();
		return userRepository.save(userDocument);
	}

	public LoginResponse login(LoginRequest loginRequest) {
		Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(loginRequest.getUserName(), loginRequest.getPassword()));
		UserDetails userDetails = (UserDetails) authentication.getPrincipal();
		String token = jwtService.generateToken(userDetails);
		return LoginResponse.builder().token(token).tokenType("Bearer").userName(userDetails.getUsername()).build();
	}

	/*
	 * public void createAdmin() { if (userRepository.existsByUserName("admin")) {
	 * throw new RuntimeException("Admin already exists."); } UserDocument admin =
	 * UserDocument.builder().userName("admin").email("admin@example.com")
	 * .password(passwordEncoder.encode("Admin@123")).roles(Set.of("ROLE_ADMIN")).
	 * enabled(true).build(); userRepository.save(admin); }
	 * 
	 * public void updateAdminRole() { UserDocument admin =
	 * userRepository.findByUserName("admin") .orElseThrow(() -> new
	 * RuntimeException("Admin not found")); admin.setRoles(Set.of("ROLE_ADMIN"));
	 * userRepository.save(admin);
	 * 
	 * }
	 */

}