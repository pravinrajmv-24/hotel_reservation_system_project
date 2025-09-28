package com.paritech.hotel.controller;

// Importing Reservation and User models, services, and Spring Security Authentication
import com.paritech.hotel.model.Reservation;
import com.paritech.hotel.model.User;
import com.paritech.hotel.service.ReservationService;
import com.paritech.hotel.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@Controller // Marks this class as a Spring MVC controller
@RequestMapping("/api") // Base URL path for all endpoints in this controller
public class ApiReservationController {

	private final ReservationService reservationService; // Service to manage reservation operations
	private final UserService userService; // Service to manage user operations

	// Constructor-based dependency injection for ReservationService and UserService
	public ApiReservationController(ReservationService reservationService, UserService userService) {
		this.reservationService = reservationService;
		this.userService = userService;
	}

	@PostMapping("/reservations") // Maps HTTP POST requests to /api/reservations
	public String createReservation(@ModelAttribute Reservation reservation, Authentication authentication) {
		// Check if the user is authenticated; if not, redirect to login page
		if (authentication == null || !authentication.isAuthenticated()) {
			return "redirect:/signin";
		}

		// Get the email of the logged-in user from the authentication object
		String userEmail = authentication.getName();

		// Find the User object from the database by email
		Optional<User> userOpt = userService.findByEmail(userEmail);

		// If the user exists, link the reservation to this user
		userOpt.ifPresent(reservation::setUser);

		// Save the reservation to the database
		reservationService.saveReservation(reservation);

		// After saving, redirect the user to the reservations list page
		return "redirect:/reservations";
	}
}
