package com.project.Car_pool.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Car_pool.model.Ride;

public interface RideRepository extends JpaRepository<Ride, Long> {

	Optional<Ride> findByActiveTrue();

}
