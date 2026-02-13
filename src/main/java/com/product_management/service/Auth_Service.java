package com.product_management.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.product_management.dto.JwtResponseDTO;
import com.product_management.dto.LoginRequestDTO;
import com.product_management.dto.SignupRequestDTO;
import com.product_management.exception.DuplicateResourceException;
import com.product_management.exception.ResourceNotFoundException;
import com.product_management.model.Role;
import com.product_management.model.User;
import com.product_management.repository.Role_Repository;
import com.product_management.repository.User_Repository;
import com.product_management.security.JwtTokenProvider;

@Service
public class Auth_Service {

	@Autowired
	private User_Repository userRepository;

	@Autowired
	private Role_Repository roleRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtTokenProvider jwtTokenProvider;


	public String registerUser(SignupRequestDTO signupRequest) {
		
		// Check if username exists
		if (userRepository.existsByUsername(signupRequest.getUsername())) {
			throw new DuplicateResourceException("Username is already taken");
		}

		// Check if email exists
		if (userRepository.existsByEmail(signupRequest.getEmail())) {
			throw new DuplicateResourceException("Email is already in use");
		}

		// Create new user
		User user = new User();
		user.setUsername(signupRequest.getUsername());
		user.setEmail(signupRequest.getEmail());
		
		// Encrypt password using BCrypt
		user.setPassword(passwordEncoder.encode(signupRequest.getPassword()));
		
		user.setEnabled(true);

		// Assign roles
		Set<Role> roles = new HashSet<>();
		
		if (signupRequest.getRoles() == null || signupRequest.getRoles().isEmpty()) {
			// Default role is USER
			Role userRole = roleRepository.findByName("USER")
					.orElseThrow(() -> new ResourceNotFoundException("Role USER not found"));
			roles.add(userRole);
		} else {
			// Assign requested roles
			for (String roleName : signupRequest.getRoles()) {
				Role role = roleRepository.findByName(roleName)
						.orElseThrow(() -> new ResourceNotFoundException("Role not found: " + roleName));
				roles.add(role);
			}
		}
		
		user.setRoles(roles);

		// Save user
		userRepository.save(user);

		return "User registered successfully";
	}


	public JwtResponseDTO loginUser(LoginRequestDTO loginRequest) {
	
		Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(
						loginRequest.getUsername(),
						loginRequest.getPassword()
				)
		);

		// Set authentication in security context
		SecurityContextHolder.getContext().setAuthentication(authentication);

		// Get user details
		UserDetails userDetails = (UserDetails) authentication.getPrincipal();

		// Generate JWT token
		String token = jwtTokenProvider.generateToken(userDetails);

		// Get user from database to fetch ID and email
		User user = userRepository.findByUsername(userDetails.getUsername())
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));

		// Extract role names
		List<String> roles = userDetails.getAuthorities().stream()
				.map(authority -> authority.getAuthority())
				.collect(Collectors.toList());

		// Create and return response
		return new JwtResponseDTO(
				token,
				user.getId(),
				user.getUsername(),
				user.getEmail(),
				roles
		);
	}

}
