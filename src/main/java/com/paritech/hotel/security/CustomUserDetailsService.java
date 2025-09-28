package com.paritech.hotel.security;

import java.util.Collections;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.paritech.hotel.model.User;
import com.paritech.hotel.Repository.UserRepository;

@Service // Marks this class as a Spring service, making it available for dependency
			// injection
public class CustomUserDetailsService implements UserDetailsService {

	@Autowired
	private UserRepository userRepository; // Injects UserRepository to access user data from the database

	// Implements method to load user details for Spring Security authentication
	// Supports login using either email or username
	@Override
	public UserDetails loadUserByUsername(String emailOrUsername) throws UsernameNotFoundException {
		// Try to find user by email first
		Optional<User> opt = userRepository.findByEmail(emailOrUsername);

		// If not found by email, try to find user by username
		if (!opt.isPresent()) {
			opt = userRepository.findByUsername(emailOrUsername);
		}

		// If user not found by either, throw UsernameNotFoundException
		User user = opt.orElseThrow(() -> new UsernameNotFoundException("User not found: " + emailOrUsername));

		// Wrap User entity into Spring Security's UserDetails object
		// Sets the username as email, password, and assigns role for authorities
		// Collections.singleton(() -> user.getRole()) provides a single authority based
		// on user's role
		return new org.springframework.security.core.userdetails.User(user.getEmail(), // Principal username (used in
																						// Authentication.getName())
				user.getPassword(), // Password (already encoded in database)
				Collections.singleton(() -> user.getRole()) // Granted authorities/roles
		);
	}
}
