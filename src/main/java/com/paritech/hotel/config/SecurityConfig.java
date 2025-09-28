package com.paritech.hotel.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.paritech.hotel.security.CustomUserDetailsService;

// Marks this class as a configuration class for Spring
@Configuration
public class SecurityConfig {

	// Injects the custom UserDetailsService to load user data during authentication
	@Autowired
	private CustomUserDetailsService customUserDetailsService;

	// Defines a Bean for password encoding using BCrypt (secure hashing algorithm)
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	// Configures AuthenticationManager to use our CustomUserDetailsService for
	// authentication
	@Bean
	public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
		// Get the AuthenticationManagerBuilder from HttpSecurity
		AuthenticationManagerBuilder authBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);

		// Set the userDetailsService and password encoder
		authBuilder.userDetailsService(customUserDetailsService).passwordEncoder(passwordEncoder());

		// Build and return the AuthenticationManager
		return authBuilder.build();
	}

	// Defines the security filter chain for handling HTTP security
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(auth -> auth
				// Allow public access to these URLs without authentication
				.requestMatchers("/signin", "/css/**", "/js/**", "/images/**", "/api/auth/**").permitAll()
				// All other requests require authentication
				.anyRequest().authenticated()).formLogin(form -> form
						// Custom login page URL
						.loginPage("/signin")
						// URL to submit login form
						.loginProcessingUrl("/perform_login")
						// Redirect after successful login
						.defaultSuccessUrl("/home", true)
						// Redirect if login fails
						.failureUrl("/signin?error=true").permitAll())
				.logout(logout -> logout
						// URL to perform logout
						.logoutUrl("/logout")
						// Redirect after successful logout
						.logoutSuccessUrl("/signin?logout=true").permitAll())
				// CSRF is disabled for development convenience; should be enabled in production
				.csrf(csrf -> csrf.disable());

		// Build and return the security filter chain
		return http.build();
	}
}
