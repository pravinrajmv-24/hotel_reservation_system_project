package com.paritech.hotel.model;

import jakarta.persistence.*;

// This class represents a User entity in the database.
@Entity
// Maps this entity to the "users" table in the database.
@Table(name = "users")
public class User {

	// Primary key of the table, auto-generated using IDENTITY strategy.
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	// User email, must be unique and cannot be null.
	@Column(nullable = false, unique = true)
	private String email;

	// Username for login, must be unique and cannot be null.
	@Column(nullable = false, unique = true)
	private String username;

	// Password for authentication, cannot be null.
	// It should be stored in encoded form (e.g., BCrypt).
	@Column(nullable = false)
	private String password;

	// Role of the user (e.g., ROLE_USER, ROLE_ADMIN), cannot be null.
	@Column(nullable = false)
	private String role;

	// Getter for ID
	public Long getId() {
		return id;
	}

	// Setter for ID
	public void setId(Long id) {
		this.id = id;
	}

	// Getter for email
	public String getEmail() {
		return email;
	}

	// Setter for email
	public void setEmail(String email) {
		this.email = email;
	}

	// Getter for username
	public String getUsername() {
		return username;
	}

	// Setter for username
	public void setUsername(String username) {
		this.username = username;
	}

	// Getter for password
	public String getPassword() {
		return password;
	}

	// Setter for password
	public void setPassword(String password) {
		this.password = password;
	}

	// Getter for role
	public String getRole() {
		return role;
	}

	// Setter for role
	public void setRole(String role) {
		this.role = role;
	}
}
