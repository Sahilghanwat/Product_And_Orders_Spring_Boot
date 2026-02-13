package com.product_management.dto;

import java.math.BigDecimal;

public class ProductResponseDTO {

	private Long id;
	private String name;
	private String description;
	private BigDecimal price;
	private Boolean enabled;
	private Long categoryId;
	private String categoryName;
	private Integer availableStock;
	private Boolean inStock;

	// Default Constructor
	public ProductResponseDTO() {
		super();
	}

	// Full Constructor
	public ProductResponseDTO(Long id, String name, String description, BigDecimal price, Boolean enabled,
			Long categoryId, String categoryName, Integer availableStock, Boolean inStock) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.price = price;
		this.enabled = enabled;
		this.categoryId = categoryId;
		this.categoryName = categoryName;
		this.availableStock = availableStock;
		this.inStock = inStock;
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

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public Boolean getEnabled() {
		return enabled;
	}

	public void setEnabled(Boolean enabled) {
		this.enabled = enabled;
	}

	public Long getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public Integer getAvailableStock() {
		return availableStock;
	}

	public void setAvailableStock(Integer availableStock) {
		this.availableStock = availableStock;
	}

	public Boolean getInStock() {
		return inStock;
	}

	public void setInStock(Boolean inStock) {
		this.inStock = inStock;
	}

}
