package com.product_management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.product_management.dto.JwtResponseDTO;
import com.product_management.dto.LoginRequestDTO;
import com.product_management.dto.SignupRequestDTO;
import com.product_management.service.Auth_Service;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class Auth_Controller {

	@Autowired
	private Auth_Service authService;


	@PostMapping("/signup")
	public ResponseEntity<String> registerUser(@Valid @RequestBody SignupRequestDTO signupRequest) {
		
		String message = authService.registerUser(signupRequest);
		
		
		return new ResponseEntity<>(message, HttpStatus.CREATED);
	}

	
	@PostMapping("/login")
	public ResponseEntity<JwtResponseDTO> loginUser(@Valid @RequestBody LoginRequestDTO loginRequest) {
		
		JwtResponseDTO jwtResponse = authService.loginUser(loginRequest);
		
		
		return ResponseEntity.ok(jwtResponse);
	}

}
