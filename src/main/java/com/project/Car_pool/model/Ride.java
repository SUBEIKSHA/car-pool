package com.project.Car_pool.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
@Entity
@Table(name = "rides", schema = "app")
public class Ride {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @NotBlank
    private String origin;
 
    @NotBlank
    private String destination;
    
    private LocalDateTime rideTime;
 
    @NotNull
    private Integer availableSeats;
 
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "driver_id", nullable = false)
    private User driver;
 
    private boolean active = true;
    
    public Ride() {
    	
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getOrigin() {
		return origin;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public Integer getAvailableSeats() {
		return availableSeats;
	}

	public void setAvailableSeats(Integer availableSeats) {
		this.availableSeats = availableSeats;
	}

	public User getDriver() {
		return driver;
	}

	public void setDriver(User driver) {
		this.driver = driver;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public LocalDateTime getRideTime() {
		return rideTime;
	}

	public void setRideTime(LocalDateTime rideTime) {
		this.rideTime = rideTime;
	}

	public Ride(@NotBlank String origin, @NotBlank String destination, LocalDateTime rideTime,
			@NotNull Integer availableSeats, User driver) {
		this.origin = origin;
		this.destination = destination;
		this.rideTime = rideTime;
		this.driver = driver;
		this.availableSeats=availableSeats;
	}
    
    
}
