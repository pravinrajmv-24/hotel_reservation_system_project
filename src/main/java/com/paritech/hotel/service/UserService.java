package com.paritech.hotel.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.paritech.hotel.model.User;
import com.paritech.hotel.Repository.UserRepository;

import java.util.Optional;

@Service // Marks this class as a Spring service component, making it eligible for
			// component scanning and dependency injection
public class UserService {

	@Autowired
	private UserRepository userRepository;
	// Injects the UserRepository to interact with the database (CRUD operations for
	// User entity)

	private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
	// Password encoder to hash user passwords before saving them for security

	// Registers a new user
	public User registerUser(User user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		// Hashes the raw password using BCrypt before saving to the database
		return userRepository.save(user);
		// Saves the user entity to the database and returns the saved instance
	}

	// Checks if a user with the given email already exists
	public boolean existsByEmail(String email) {
		return userRepository.findByEmail(email).isPresent();
		// Queries the repository for a user with the provided email and returns true if
		// found
	}

	// Checks if a user with the given username already exists
	public boolean existsByUsername(String username) {
		return userRepository.findByUsername(username).isPresent();
		// Queries the repository for a user with the provided username and returns true
		// if found
	}

	// Finds a user by email
	public Optional<User> findByEmail(String email) {
		return userRepository.findByEmail(email);
		// Returns an Optional containing the User if found, or empty if not found
	}

	// Finds a user by username
	public Optional<User> findByUsername(String username) {
		return userRepository.findByUsername(username);
		// Returns an Optional containing the User if found, or empty if not found
	}

	// Finds a user by their database ID
	public Optional<User> findById(Long id) {
		return userRepository.findById(id);
		// Returns an Optional containing the User if found, or empty if not found
	}
}
