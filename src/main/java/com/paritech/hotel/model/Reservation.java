package com.paritech.hotel.model;

import jakarta.persistence.*;
import java.time.LocalDate;

// Marks this class as a JPA entity mapped to a database table
@Entity
// Specifies the table name in the database
@Table(name = "reservation")
public class Reservation {

	// Marks this field as the primary key
	@Id
	// Auto-generates the primary key value (auto-increment)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer reservationId;

	// Date when the reservation starts
	private LocalDate reservationFromDate;

	// Number of children included in the reservation
	private Integer reservationNumOfChildren;

	// Indicates if open buffet is included (Yes/No)
	private String reservationOpenBuffet;

	// Number of persons included in the reservation
	private Integer reservationNumOfPerson;

	// Total price of the reservation
	private Integer reservationPrice;

	// Type or name of the room booked
	private String reservationRoom;

	// Number of rooms booked
	private Integer reservationNumOfRooms;

	// Number of days the reservation will stay
	private Integer reservationStayDays;

	// Many reservations can belong to one user (Many-to-One relationship)
	@ManyToOne(fetch = FetchType.LAZY) // Lazy fetching to improve performance
	@JoinColumn(name = "reservation_user_id") // Foreign key column in reservation table
	private User user;

	// ---------- Getters and Setters ----------

	public Integer getReservationId() {
		return reservationId;
	}

	public void setReservationId(Integer reservationId) {
		this.reservationId = reservationId;
	}

	public LocalDate getReservationFromDate() {
		return reservationFromDate;
	}

	public void setReservationFromDate(LocalDate reservationFromDate) {
		this.reservationFromDate = reservationFromDate;
	}

	public Integer getReservationNumOfChildren() {
		return reservationNumOfChildren;
	}

	public void setReservationNumOfChildren(Integer reservationNumOfChildren) {
		this.reservationNumOfChildren = reservationNumOfChildren;
	}

	public String getReservationOpenBuffet() {
		return reservationOpenBuffet;
	}

	public void setReservationOpenBuffet(String reservationOpenBuffet) {
		this.reservationOpenBuffet = reservationOpenBuffet;
	}

	public Integer getReservationNumOfPerson() {
		return reservationNumOfPerson;
	}

	public void setReservationNumOfPerson(Integer reservationNumOfPerson) {
		this.reservationNumOfPerson = reservationNumOfPerson;
	}

	public Integer getReservationPrice() {
		return reservationPrice;
	}

	public void setReservationPrice(Integer reservationPrice) {
		this.reservationPrice = reservationPrice;
	}

	public String getReservationRoom() {
		return reservationRoom;
	}

	public void setReservationRoom(String reservationRoom) {
		this.reservationRoom = reservationRoom;
	}

	public Integer getReservationNumOfRooms() {
		return reservationNumOfRooms;
	}

	public void setReservationNumOfRooms(Integer reservationNumOfRooms) {
		this.reservationNumOfRooms = reservationNumOfRooms;
	}

	public Integer getReservationStayDays() {
		return reservationStayDays;
	}

	public void setReservationStayDays(Integer reservationStayDays) {
		this.reservationStayDays = reservationStayDays;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
}
