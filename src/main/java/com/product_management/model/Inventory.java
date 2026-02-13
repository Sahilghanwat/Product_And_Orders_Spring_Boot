package com.product_management.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "inventory")
public class Inventory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	
	@OneToOne
	@JoinColumn(name = "product_id", nullable = false, unique = true)
	private Product product;

	@Column(name = "quantity", nullable = false)
	private Integer quantity = 0;

	@Column(name = "last_updated", nullable = false)
	private LocalDateTime lastUpdated;

	
	public Inventory() {
		super();
		this.quantity = 0;
		this.lastUpdated = LocalDateTime.now();
	}

	
	public Inventory(Product product, Integer quantity) {
		super();
		this.product = product;
		this.quantity = quantity;
		this.lastUpdated = LocalDateTime.now();
	}

	
	public Inventory(Long id, Product product, Integer quantity, LocalDateTime lastUpdated) {
		super();
		this.id = id;
		this.product = product;
		this.quantity = quantity;
		this.lastUpdated = lastUpdated != null ? lastUpdated : LocalDateTime.now();
	}

	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
		this.lastUpdated = LocalDateTime.now();
	}

	public LocalDateTime getLastUpdated() {
		return lastUpdated;
	}

	public void setLastUpdated(LocalDateTime lastUpdated) {
		this.lastUpdated = lastUpdated;
	}

}
