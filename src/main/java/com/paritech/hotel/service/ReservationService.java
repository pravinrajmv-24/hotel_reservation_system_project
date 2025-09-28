package com.paritech.hotel.service;

import com.paritech.hotel.model.Reservation;
import com.paritech.hotel.Repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Marks this class as a Spring service component for dependency injection
public class ReservationService {
	private final ReservationRepository reservationRepository; // Repository for Reservation entity CRUD operations

	// Constructor-based dependency injection for ReservationRepository
	public ReservationService(ReservationRepository reservationRepository) {
		this.reservationRepository = reservationRepository;
	}

	// Retrieve all reservations from the database
	public List<Reservation> getAllReservations() {
		return reservationRepository.findAll();
	}

	// Retrieve all reservations for a specific user by their userId
	public List<Reservation> getReservationsByUserId(Integer userId) {
		return reservationRepository.findByUser_Id(userId);
	}

	// Retrieve a reservation by its ID, throws exception if not found
	public Reservation getReservationById(Integer id) {
		return reservationRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Invalid reservation ID: " + id));
	}

	// Delete a reservation by its ID
	public void deleteReservation(Integer id) {
		reservationRepository.deleteById(id);
	}

	// Save a new reservation or update an existing one
	public Reservation saveReservation(Reservation reservation) {
		return reservationRepository.save(reservation);
	}

	// Update an existing reservation with new details
	public void updateReservation(Integer id, Reservation updatedReservation) {
		// Fetch the existing reservation by ID
		Reservation existing = getReservationById(id);

		// Update all fields with the values from the incoming reservation
		existing.setReservationFromDate(updatedReservation.getReservationFromDate());
		existing.setReservationNumOfChildren(updatedReservation.getReservationNumOfChildren());
		existing.setReservationNumOfPerson(updatedReservation.getReservationNumOfPerson());
		existing.setReservationOpenBuffet(updatedReservation.getReservationOpenBuffet());
		existing.setReservationPrice(updatedReservation.getReservationPrice());
		existing.setReservationRoom(updatedReservation.getReservationRoom());
		existing.setReservationNumOfRooms(updatedReservation.getReservationNumOfRooms());
		existing.setReservationStayDays(updatedReservation.getReservationStayDays());

		// Save the updated reservation back to the database
		reservationRepository.save(existing);
	}
}
