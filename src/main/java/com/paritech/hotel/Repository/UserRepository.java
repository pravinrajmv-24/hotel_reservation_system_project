package com.paritech.hotel.Repository;

import com.paritech.hotel.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// This interface is a Spring Data JPA repository for the User entity.
// It extends JpaRepository which provides basic CRUD operations, pagination, and sorting for User objects.
// The generic types <User, Long> specify that this repository manages User entities and the primary key type is Long.
public interface UserRepository extends JpaRepository<User, Long> {

	// Custom query method to find a User by their email address.
	// Returns an Optional<User> to handle cases where no user exists with the given
	// email.
	Optional<User> findByEmail(String email);

	// Custom query method to find a User by their username.
	// Returns an Optional<User> to handle cases where no user exists with the given
	// username.
	Optional<User> findByUsername(String username);
}
