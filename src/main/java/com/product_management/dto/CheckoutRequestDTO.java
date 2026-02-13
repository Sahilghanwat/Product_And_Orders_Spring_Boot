package com.product_management.dto;

import jakarta.validation.constraints.NotNull;

public class CheckoutRequestDTO {

	@NotNull(message = "Address ID is required")
	private Long addressId;

	// Default Constructor
	public CheckoutRequestDTO() {
		super();
	}

	// Constructor
	public CheckoutRequestDTO(Long addressId) {
		super();
		this.addressId = addressId;
	}

	// Getters and Setters

	public Long getAddressId() {
		return addressId;
	}

	public void setAddressId(Long addressId) {
		this.addressId = addressId;
	}

}
