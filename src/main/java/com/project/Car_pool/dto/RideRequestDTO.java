package com.project.Car_pool.dto;

import java.time.LocalDateTime;

public class RideRequestDTO {
    private String origin;
    private String destination;
    private Integer availableSeats;
    private LocalDateTime rideTime;
    
    public LocalDateTime getRideTime() {
		return rideTime;
	}
	public void setRideTime(LocalDateTime rideTime) {
		this.rideTime = rideTime;
	}
	private Long driverId;
	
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
	public Long getDriverId() {
		return driverId;
	}
	public void setDriverId(Long driverId) {
		this.driverId = driverId;
	}
    
    
}
