package com.paritech.hotel.Repository;

import com.paritech.hotel.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/**
 * ReservationRepository is a Spring Data JPA repository interface for managing
 * Reservation entities in the database.
 *
 * It extends JpaRepository, which provides CRUD operations and pagination
 * support.
 * 
 * @Entity: Reservation
 * @Id Type: Integer
 */
public interface ReservationRepository extends JpaRepository<Reservation, Integer> {

	/**
	 * Custom query method to find all reservations associated with a specific user.
	 * 
	 * Spring Data JPA automatically implements this method based on its naming
	 * convention.
	 *
	 * @param userId The ID of the user whose reservations we want to retrieve.
	 * @return List of Reservation objects belonging to the given user.
	 */
	List<Reservation> findByUser_Id(Integer userId);
}
