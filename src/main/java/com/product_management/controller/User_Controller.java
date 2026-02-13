package com.product_management.controller;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.product_management.dto.JwtResponseDTO;
import com.product_management.service.User_Service;

@RestController
@RequestMapping("/api/users")
@PreAuthorize("hasRole('SUPER_ADMIN')")//Checks Acces Befour PER Methode Execution
public class User_Controller {

	@Autowired
	private User_Service userService;

	// Get all users
	@GetMapping
	public ResponseEntity<List<JwtResponseDTO>> getAllUsers() {
		List<JwtResponseDTO> users = userService.getAllUsers();
		return ResponseEntity.ok(users);
	}

	// Get user by ID
	@GetMapping("/{id}")
	public ResponseEntity<JwtResponseDTO> getUserById(@PathVariable Long id) {
		JwtResponseDTO user = userService.getUserById(id);
		return ResponseEntity.ok(user);
	}

	// Update user roles
	@PutMapping("/{id}/roles")
	public ResponseEntity<JwtResponseDTO> updateUserRoles(@PathVariable Long id, @RequestBody Set<String> roles) {
		JwtResponseDTO user = userService.updateUserRoles(id, roles);
		return ResponseEntity.ok(user);
	}

	// Enable/Disable user
	@PutMapping("/{id}/toggle-status")
	public ResponseEntity<JwtResponseDTO> toggleUserStatus(@PathVariable Long id) {
		JwtResponseDTO user = userService.toggleUserStatus(id);
		return ResponseEntity.ok(user);
	}

}
