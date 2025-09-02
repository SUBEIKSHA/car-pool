package com.project.Car_pool.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.project.Car_pool.dto.UserDTO;
import com.project.Car_pool.dto.loginDTO;
import com.project.Car_pool.model.Role;
import com.project.Car_pool.model.User;
import com.project.Car_pool.repository.UserRepository;


@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	public boolean validateStepOne(UserDTO dto) {
        return userRepository.findByEmail(dto.getEmail()).isEmpty();
    }
	public User register(UserDTO dto) {
		if(userRepository.existsByEmail(dto.getEmail())) {
			throw new RuntimeException("Email already exists");
		}
		 if (!dto.getPassword().equals(dto.getConfirmPassword())) {
	            throw new IllegalArgumentException("Passwords do not match");}
		User user=new User();
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		Role roleEnum = Role.valueOf(dto.getRole().toUpperCase());
		user.setRole(roleEnum);
		user.setPhoneNumber(dto.getPhoneNumber());
		user.setPassword(dto.getPassword());
		return userRepository.save(user);
	}
	
	public ResponseEntity<?> login(loginDTO dto){
		Optional<User> userlist=userRepository.findByEmail(dto.getEmail());
		if(userlist.isEmpty()) {
			return ResponseEntity.status(404).body("User not found");
		}
		User user=userlist.get();
		if(!user.getPassword().equals(dto.getPassword())) {
			return ResponseEntity.status(404).body("Invalid credentials");
		}
		return ResponseEntity.ok("Login successful");
	}
	

	public ResponseEntity<?> changePassword(Long id, String oldPassword, String newPassword) {
        User user = userRepository.getUserById(id);
        if (!user.getPassword().equals(oldPassword)) {
            return ResponseEntity.status(401).body("Old password is incorrect");
        }
        user.setPassword(newPassword);
        userRepository.save(user);
        return ResponseEntity.ok("Password changed successfully");
    }

}
