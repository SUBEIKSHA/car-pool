package com.project.Car_pool.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.Car_pool.dto.BookingRequestDTO;
import com.project.Car_pool.dto.BookingResponseDTO;
import com.project.Car_pool.model.Booking;
import com.project.Car_pool.model.BookingStatus;
import com.project.Car_pool.model.Ride;
import com.project.Car_pool.model.Role;
import com.project.Car_pool.model.User;
import com.project.Car_pool.repository.BookingRepository;
import com.project.Car_pool.repository.RideRepository;
import com.project.Car_pool.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class BookingService {
	@Autowired
	 private BookingRepository bookingRepository;
	@Autowired
	    private RideRepository rideRepository;
	@Autowired
	    private UserRepository userRepository;
	 
	   
	 
	    @Transactional
	    public BookingResponseDTO createBooking(BookingRequestDTO request) {
	        Ride ride = rideRepository.findById(request.getRideId())
	                .orElseThrow(() -> new RuntimeException("Ride not found with ID: " + request.getRideId()));
	 
	        if (!ride.isActive()) {
	            throw new RuntimeException("This ride is no longer active.");
	        }
	 
	        User passenger = userRepository.findById(request.getPassengerId())
	                .orElseThrow(() -> new RuntimeException("Passenger not found with ID: " + request.getPassengerId()));
	 
	        if (passenger.getRole() != Role.PASSENGER) {
	            throw new RuntimeException("Only users with PASSENGER role can book rides.");
	        }
	 
	        int seatsRequested = (request.getSeatsRequested() == null || request.getSeatsRequested() < 1) ? 1 : request.getSeatsRequested();
	 
	        if (ride.getAvailableSeats() < seatsRequested) {
	            throw new RuntimeException("Not enough seats available. Available: " + ride.getAvailableSeats());
	        }
	 
	        // decrement seats and save ride
	        ride.setAvailableSeats(ride.getAvailableSeats() - seatsRequested);
	        rideRepository.save(ride);
	 
	        Booking booking = new Booking(ride, passenger, seatsRequested, BookingStatus.CONFIRMED);
	        Booking saved = bookingRepository.save(booking);
	 
	        BookingResponseDTO resp = new BookingResponseDTO();
	        resp.setBookingId(saved.getId());
	        resp.setRideId(ride.getId());
	        resp.setPassengerId(passenger.getId());
	        resp.setSeatsBooked(saved.getSeatsBooked());
	        resp.setStatus(saved.getStatus().name());
	 
	        return resp;
	    }
}
