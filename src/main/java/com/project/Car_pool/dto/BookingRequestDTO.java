package com.project.Car_pool.dto;

import java.time.LocalDateTime;

public class BookingRequestDTO {
	private Long rideId;
    private Long passengerId;
    private Integer seatsRequested = 1;
	public Long getRideId() {
		return rideId;
	}
	public void setRideId(Long rideId) {
		this.rideId = rideId;
	}
	public Long getPassengerId() {
		return passengerId;
	}
	public void setPassengerId(Long passengerId) {
		this.passengerId = passengerId;
	}
	public Integer getSeatsRequested() {
		return seatsRequested;
	}
	public void setSeatsRequested(Integer seatsRequested) {
		this.seatsRequested = seatsRequested;
	}
    
}
