package com.product_management.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;


public class OrderResponseDTO {

	private Long orderId;
	private String status;
	private BigDecimal totalAmount;
	private LocalDateTime orderDate;
	private AddressDTO deliveryAddress;
	private List<OrderItemDTO> items;

	// Default Constructor
	public OrderResponseDTO() {
		super();
	}

	// Full Constructor
	public OrderResponseDTO(Long orderId, String status, BigDecimal totalAmount, LocalDateTime orderDate,
			AddressDTO deliveryAddress, List<OrderItemDTO> items) {
		super();
		this.orderId = orderId;
		this.status = status;
		this.totalAmount = totalAmount;
		this.orderDate = orderDate;
		this.deliveryAddress = deliveryAddress;
		this.items = items;
	}

	// Getters and Setters

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public LocalDateTime getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(LocalDateTime orderDate) {
		this.orderDate = orderDate;
	}

	public AddressDTO getDeliveryAddress() {
		return deliveryAddress;
	}

	public void setDeliveryAddress(AddressDTO deliveryAddress) {
		this.deliveryAddress = deliveryAddress;
	}

	public List<OrderItemDTO> getItems() {
		return items;
	}

	public void setItems(List<OrderItemDTO> items) {
		this.items = items;
	}

}
