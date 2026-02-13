package com.product_management.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public class ProductRequestDTO {

	@NotBlank(message = "Product name is required")
	@Size(min = 3, max = 200, message = "Product name must be between 3 and 200 characters")
	private String name;

	@Size(max = 1000, message = "Description must be less than 1000 characters")
	private String description;

	@NotNull(message = "Price is required")
	@DecimalMin(value = "0.01", message = "Price must be greater than 0")
	private BigDecimal price;

	@NotNull(message = "Category ID is required")
	private Long categoryId;

	private Integer initialStock; // Initial stock when creating product

	// Default Constructor
	public ProductRequestDTO() {
		super();
		this.initialStock = 0;
	}

	// Full Constructor
	public ProductRequestDTO(String name, String description, BigDecimal price, Long categoryId, Integer initialStock) {
		super();
		this.name = name;
		this.description = description;
		this.price = price;
		this.categoryId = categoryId;
		this.initialStock = initialStock != null ? initialStock : 0;
	}

	// Getters and Setters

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

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public Long getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}

	public Integer getInitialStock() {
		return initialStock;
	}

	public void setInitialStock(Integer initialStock) {
		this.initialStock = initialStock;
	}

}
