package com.product_management.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	@ManyToOne
	@JoinColumn(name = "address_id", nullable = false)
	private Address address;

	@Column(name = "total_amount", nullable = false, precision = 10, scale = 2)
	private BigDecimal totalAmount;

	@Column(name = "status", nullable = false, length = 20)
	private String status; 

	@Column(name = "order_date", nullable = false)
	private LocalDateTime orderDate;

	
	public Order() {
		super();
		this.status = "PENDING";
		this.orderDate = LocalDateTime.now();
	}


	public Order(User user, Address address, BigDecimal totalAmount) {
		super();
		this.user = user;
		this.address = address;
		this.totalAmount = totalAmount;
		this.status = "PENDING";
		this.orderDate = LocalDateTime.now();
	}

	
	public Order(Long id, User user, Address address, BigDecimal totalAmount, String status, LocalDateTime orderDate) {
		super();
		this.id = id;
		this.user = user;
		this.address = address;
		this.totalAmount = totalAmount;
		this.status = status;
		this.orderDate = orderDate != null ? orderDate : LocalDateTime.now();
	}

	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDateTime getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(LocalDateTime orderDate) {
		this.orderDate = orderDate;
	}

}
