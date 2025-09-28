package com.paritech.hotel.controller;

import com.paritech.hotel.dto.SignupRequest;
import com.paritech.hotel.model.User;
import com.paritech.hotel.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Marks this class as a REST controller and allows it to handle HTTP requests
@RestController
// Base URL mapping for all endpoints in this controller
@RequestMapping("/api/auth")
public class AuthController {

	// Injects UserService to handle business logic related to user management
	@Autowired
	private UserService userService;

	// Handles HTTP POST requests to /api/auth/signup
	// Accepts form data for user registration
	@PostMapping("/signup")
	public ResponseEntity<String> register(@ModelAttribute SignupRequest signupRequest) {

		// Validate that password and confirm password fields match
		if (!signupRequest.getPassword().equals(signupRequest.getConfirmPassword())) {
			return ResponseEntity.badRequest().body("Passwords do not match!");
		}

		// Check if email is already registered
		if (userService.existsByEmail(signupRequest.getEmail())) {
			return ResponseEntity.badRequest().body("Email already exists!");
		}

		// Check if username is already taken
		if (userService.existsByUsername(signupRequest.getUsername())) {
			return ResponseEntity.badRequest().body("Username already exists!");
		}

		// Create a new User entity and populate it with data from signupRequest
		User user = new User();
		user.setEmail(signupRequest.getEmail());
		user.setUsername(signupRequest.getUsername());
		user.setPassword(signupRequest.getPassword()); // Password will be encoded inside UserService
		user.setRole("ROLE_USER"); // Default role assigned to new users

		// Save the new user using UserService
		userService.registerUser(user);

		// Return success response to the client
		return ResponseEntity.ok("User registered successfully!");
	}
}
