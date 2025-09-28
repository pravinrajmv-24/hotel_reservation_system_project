package com.paritech.hotel.controller;

// Importing required classes for models, services, Spring MVC, security, HTTP responses, etc.
import com.paritech.hotel.model.Reservation;
import com.paritech.hotel.model.User;
import com.paritech.hotel.service.ReservationService;
import com.paritech.hotel.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// Marks this class as a Spring MVC Controller
@Controller
// Base URL mapping for all endpoints in this controller
@RequestMapping("/reservations")
public class ReservationController {

	// Service for managing reservation data
	private final ReservationService reservationService;
	// Service for managing user data
	private final UserService userService;

	// Constructor-based dependency injection for services
	public ReservationController(ReservationService reservationService, UserService userService) {
		this.reservationService = reservationService;
		this.userService = userService;
	}

	// Handles GET requests to /reservations, /reservations/, and /reservations/list
	@GetMapping({ "", "/", "/list" })
	public String listReservations(Model model, Authentication authentication) {
		// Redirects to signin if the user is not authenticated
		if (authentication == null || !authentication.isAuthenticated()) {
			return "redirect:/signin";
		}

		// Get currently logged-in user's email
		String userEmail = authentication.getName();
		// Retrieve user from database
		Optional<User> userOpt = userService.findByEmail(userEmail);

		if (userOpt.isPresent()) {
			// Get user ID and fetch reservations for that user
			Integer userId = userOpt.get().getId().intValue();
			List<Reservation> reservations = reservationService.getReservationsByUserId(userId);
			// Add reservations to the model for Thymeleaf template
			model.addAttribute("reservations", reservations);
		} else {
			// If user not found, return empty list
			model.addAttribute("reservations", List.of());
		}

		// Return Thymeleaf template for listing reservations
		return "html/your_reservations_list";
	}

	// Handles GET request to /reservations/{id}/edit to show edit form
	@GetMapping("/{id}/edit")
	public String editReservationForm(@PathVariable Integer id, Model model) {
		// Fetch reservation by ID
		Reservation res = reservationService.getReservationById(id);
		// Add reservation to the model for editing in template
		model.addAttribute("reservation", res);
		return "html/edit_reservation_form";
	}

	// Handles POST request to /reservations/{id}/edit to update reservation
	@PostMapping("/{id}/edit")
	public String updateReservation(@PathVariable Integer id, @ModelAttribute Reservation updatedReservation) {
		// Calls service to update reservation data
		reservationService.updateReservation(id, updatedReservation);
		// Redirect back to reservations list after update
		return "redirect:/reservations";
	}

	// Handles DELETE request to /reservations/{id} to delete a reservation
	@DeleteMapping("/{id}")
	@ResponseBody // Return HTTP response body directly
	public ResponseEntity<?> deleteReservation(@PathVariable Integer id) {
		// Calls service to delete reservation by ID
		reservationService.deleteReservation(id);
		// Return HTTP 200 OK response
		return ResponseEntity.ok().build();
	}
}
