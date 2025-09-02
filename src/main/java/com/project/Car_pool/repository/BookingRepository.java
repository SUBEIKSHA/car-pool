package com.project.Car_pool.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Car_pool.model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long>{
	
}
