package com.paritech.hotel.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	// Mapping for root URL ("/") and "/signin"
	// Returns the Thymeleaf template that contains both signin and signup forms
	@GetMapping({ "/", "/signin" })
	public String signinPage() {
		// return the Thymeleaf template for signin+signup
		return "html/signin_signup_forms";
	}

	// Mapping for "/home" URL
	// Returns the home page template after successful login
	@GetMapping("/home")
	public String homePage() {
		return "html/home";
	}

	// Mapping for "/new_reservation_form" URL
	// Checks if the user is authenticated; if not, redirects to signin
	// If authenticated, returns the template for creating a new reservation
	@GetMapping("/new_reservation_form")
	public String newReservationForm(Authentication authentication) {
		if (authentication == null || !authentication.isAuthenticated()) {
			return "redirect:/signin"; // force login
		}
		return "html/new_reservation_form";
	}

	// Mapping for "/your_reservations" URL
	// Simply redirects to the canonical reservations URL for consistency
	@GetMapping("/your_reservations")
	public String yourReservationsRedirect() {
		// redirect to canonical reservations URL
		return "redirect:/reservations";
	}
}
