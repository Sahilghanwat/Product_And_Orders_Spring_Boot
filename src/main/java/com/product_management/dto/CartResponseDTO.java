package com.product_management.dto;

import java.math.BigDecimal;
import java.util.List;

public class CartResponseDTO {

	private Long cartId;
	private List<CartItemDTO> items;
	private Integer totalItems;
	private BigDecimal totalAmount;

	// Default Constructor
	public CartResponseDTO() {
		super();
	}

	// Full Constructor
	public CartResponseDTO(Long cartId, List<CartItemDTO> items, Integer totalItems, BigDecimal totalAmount) {
		super();
		this.cartId = cartId;
		this.items = items;
		this.totalItems = totalItems;
		this.totalAmount = totalAmount;
	}

	// Getters and Setters

	public Long getCartId() {
		return cartId;
	}

	public void setCartId(Long cartId) {
		this.cartId = cartId;
	}

	public List<CartItemDTO> getItems() {
		return items;
	}

	public void setItems(List<CartItemDTO> items) {
		this.items = items;
	}

	public Integer getTotalItems() {
		return totalItems;
	}

	public void setTotalItems(Integer totalItems) {
		this.totalItems = totalItems;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

}
