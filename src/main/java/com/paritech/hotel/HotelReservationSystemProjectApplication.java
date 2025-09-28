package com.paritech.hotel;

// Importing Spring Boot classes for application startup
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Indicates that this is a Spring Boot application
@SpringBootApplication
public class HotelReservationSystemProjectApplication {

	// Main method: Entry point of the Spring Boot application
	public static void main(String[] args) {
		// Bootstraps the Spring Boot application, starting the embedded server
		SpringApplication.run(HotelReservationSystemProjectApplication.class, args);
	}
}
