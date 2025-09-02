package com.project.Car_pool.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project.Car_pool.dto.UserDTO;
import com.project.Car_pool.dto.loginDTO;
import com.project.Car_pool.model.User;
import com.project.Car_pool.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/users/")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController{

	@Autowired
	private UserService userService;
	
	@PostMapping("register")
	public  ResponseEntity<User> register(@Valid @RequestBody UserDTO dto){
		User reg=userService.register(dto);
		return ResponseEntity.ok(reg); 
	}
	
	@PutMapping("login")
	public ResponseEntity<?> login(@Valid @RequestBody loginDTO dto) {
		return userService.login(dto);
	}
}
	

	
