package com.example.demo.authservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.example.demo.document.UserDocument;
import com.example.demo.exception.UserNotFoundException;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerUserDetailsService implements UserDetailsService {
	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		UserDocument userDocument = userRepository.findByUserName(username)
				.orElseThrow(() -> new UserNotFoundException("User not found"));

		return User.builder().username(userDocument.getUserName()).password(userDocument.getPassword())
				.authorities(userDocument.getRoles().toArray(new String[0])).disabled(!userDocument.isEnabled())
				.build();
	}

}
