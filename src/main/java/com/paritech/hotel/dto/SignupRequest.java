package com.paritech.hotel.dto;

// DTO (Data Transfer Object) class for handling signup requests from the frontend
public class SignupRequest {

	// Stores the username entered by the user during signup
	private String username;

	// Stores the email entered by the user during signup
	private String email;

	// Stores the password entered by the user during signup
	private String password;

	// Stores the confirmation of the password entered by the user
	private String confirmPassword;

	// Getter method for username
	public String getUsername() {
		return username;
	}

	// Setter method for username
	public void setUsername(String username) {
		this.username = username;
	}

	// Getter method for email
	public String getEmail() {
		return email;
	}

	// Setter method for email
	public void setEmail(String email) {
		this.email = email;
	}

	// Getter method for password
	public String getPassword() {
		return password;
	}

	// Setter method for password
	public void setPassword(String password) {
		this.password = password;
	}

	// Getter method for confirmPassword
	public String getConfirmPassword() {
		return confirmPassword;
	}

	// Setter method for confirmPassword
	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}
}
