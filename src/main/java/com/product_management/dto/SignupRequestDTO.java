package com.product_management.dto;

import java.util.Set;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public class SignupRequestDTO {

	@NotBlank(message = "Username is required")
	@Size(min = 3, max = 20, message = "Username must be between 3 and 20 characters")
	private String username;

	@NotBlank(message = "Email is required")
	@Email(message = "Email should be valid")
	@Size(max = 50, message = "Email must be less than 50 characters")
	private String email;

	@NotBlank(message = "Password is required")
	@Size(min = 6, max = 40, message = "Password must be between 6 and 40 characters")
	private String password;

	private Set<String> roles;  // Optional - defaults to ["USER"] if not provided

	// Default Constructor
	public SignupRequestDTO() {
		super();
	}

	// Constructor without roles
	public SignupRequestDTO(String username, String email, String password) {
		super();
		this.username = username;
		this.email = email;
		this.password = password;
	}

	// Full Constructor
	public SignupRequestDTO(String username, String email, String password, Set<String> roles) {
		super();
		this.username = username;
		this.email = email;
		this.password = password;
		this.roles = roles;
	}

	// Getters and Setters

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Set<String> getRoles() {
		return roles;
	}

	public void setRoles(Set<String> roles) {
		this.roles = roles;
	}

}
