package com.product_management.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.product_management.dto.JwtResponseDTO;
import com.product_management.exception.ResourceNotFoundException;
import com.product_management.model.Role;
import com.product_management.model.User;
import com.product_management.repository.Role_Repository;
import com.product_management.repository.User_Repository;

@Service
public class User_Service {

	@Autowired
	private User_Repository userRepository;

	@Autowired
	private Role_Repository roleRepository;

	// Get all users
	public List<JwtResponseDTO> getAllUsers() {
		List<User> users = userRepository.findAll();
		return users.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	// Get user by ID
	public JwtResponseDTO getUserById(Long id) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
		return convertToDTO(user);
	}

	// Update user roles
	@Transactional
	public JwtResponseDTO updateUserRoles(Long userId, Set<String> roleNames) {
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

		Set<Role> roles = new HashSet<>();
		for (String roleName : roleNames) {
			Role role = roleRepository.findByName(roleName)
					.orElseThrow(() -> new ResourceNotFoundException("Role not found: " + roleName));
			roles.add(role);
		}

		user.setRoles(roles);
		User updatedUser = userRepository.save(user);

		return convertToDTO(updatedUser);
	}

	// Enable/Disable user
	@Transactional
	public JwtResponseDTO toggleUserStatus(Long userId) {
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

		user.setEnabled(!user.getEnabled());
		User updatedUser = userRepository.save(user);

		return convertToDTO(updatedUser);
	}

	// Convert User to JwtResponseDTO 
	private JwtResponseDTO convertToDTO(User user) {
		List<String> roles = user.getRoles().stream()
				.map(role -> "ROLE_" + role.getName())
				.collect(Collectors.toList());

		JwtResponseDTO dto = new JwtResponseDTO();
		dto.setId(user.getId());
		dto.setUsername(user.getUsername());
		dto.setEmail(user.getEmail());
		dto.setRoles(roles);
		return dto;
	}

}
