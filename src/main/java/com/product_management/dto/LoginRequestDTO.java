package com.product_management.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginRequestDTO {

	@NotBlank(message = "Username is required")
	private String username;

	@NotBlank(message = "Password is required")
	private String password;

	// Default Constructor
	public LoginRequestDTO() {
		super();
	}

	// Parameterized Constructor
	public LoginRequestDTO(String username, String password) {
		super();
		this.username = username;
		this.password = password;
	}

	// Getters and Setters

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

}
