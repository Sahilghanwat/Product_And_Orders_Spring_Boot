package com.product_management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CategoryDTO {

	private Long id;

	@NotBlank(message = "Category name is required")
	@Size(min = 2, max = 100, message = "Category name must be between 2 and 100 characters")
	private String name;

	@Size(max = 500, message = "Description must be less than 500 characters")
	private String description;

	// Default Constructor
	public CategoryDTO() {
		super();
	}

	// Constructor without ID (for requests)
	public CategoryDTO(String name, String description) {
		super();
		this.name = name;
		this.description = description;
	}

	// Full Constructor
	public CategoryDTO(Long id, String name, String description) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
	}

	// Getters and Setters

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}
