package com.product_management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AddressDTO {

	private Long id;

	@NotBlank(message = "Street is required")
	@Size(max = 200, message = "Street must be less than 200 characters")
	private String street;

	@NotBlank(message = "City is required")
	@Size(max = 100, message = "City must be less than 100 characters")
	private String city;

	@NotBlank(message = "State is required")
	@Size(max = 100, message = "State must be less than 100 characters")
	private String state;

	@NotBlank(message = "Zip code is required")
	@Size(max = 20, message = "Zip code must be less than 20 characters")
	private String zipCode;

	@NotBlank(message = "Country is required")
	@Size(max = 100, message = "Country must be less than 100 characters")
	private String country;

	// Default Constructor
	public AddressDTO() {
		super();
	}

	// Constructor without ID
	public AddressDTO(String street, String city, String state, String zipCode, String country) {
		super();
		this.street = street;
		this.city = city;
		this.state = state;
		this.zipCode = zipCode;
		this.country = country;
	}

	// Full Constructor
	public AddressDTO(Long id, String street, String city, String state, String zipCode, String country) {
		super();
		this.id = id;
		this.street = street;
		this.city = city;
		this.state = state;
		this.zipCode = zipCode;
		this.country = country;
	}

	// Getters and Setters

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getZipCode() {
		return zipCode;
	}

	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

}
