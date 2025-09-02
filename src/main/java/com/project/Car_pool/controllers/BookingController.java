package com.project.Car_pool.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.Car_pool.service.BookingService;
import com.project.Car_pool.dto.BookingRequestDTO;
import com.project.Car_pool.dto.BookingResponseDTO;
 
@RestController
@RequestMapping("/api/bookings")
public class BookingController {
	@Autowired
    private BookingService bookingService;
 
 
    @PostMapping("/book")
    public ResponseEntity<?> createBooking(@RequestBody BookingRequestDTO request) {
        try {
            BookingResponseDTO response = bookingService.createBooking(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
}
 
