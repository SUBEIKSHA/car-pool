package com.project.Car_pool.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "booking", schema = "app")
public class Booking {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@ManyToOne
@JoinColumn(name = "ride_id", nullable = false)
private Ride ride;

@ManyToOne
@JoinColumn(name = "passenger_id", nullable = false)
private User passenger;

private Integer seatsBooked=1;

@Enumerated(EnumType.STRING)
@Column(nullable = false)
private BookingStatus status=BookingStatus.CONFIRMED;

public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public Ride getRide() {
	return ride;
}

public void setRide(Ride ride) {
	this.ride = ride;
}

public User getPassenger() {
	return passenger;
}

public void setPassenger(User passenger) {
	this.passenger = passenger;
}

public Integer getSeatsBooked() {
	return seatsBooked;
}

public void setSeatsBooked(Integer seatsBooked) {
	this.seatsBooked = seatsBooked;
}

public BookingStatus getStatus() {
	return status;
}

public void setStatus(BookingStatus status) {
	this.status = status;
}

public Booking() {
	
}

public Booking(Ride ride, User passenger, Integer seatsBooked, BookingStatus status) {
	this.ride = ride;
	this.passenger = passenger;
	this.seatsBooked = seatsBooked;
	this.status = status;
}


}
