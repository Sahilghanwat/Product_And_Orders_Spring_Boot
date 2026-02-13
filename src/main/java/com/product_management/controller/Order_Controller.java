package com.product_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.product_management.dto.CheckoutRequestDTO;
import com.product_management.dto.OrderResponseDTO;
import com.product_management.service.Order_Service;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/orders")
public class Order_Controller {

	@Autowired
	private Order_Service orderService;

	// Checkout and place order
	@PostMapping("/checkout")
	public ResponseEntity<OrderResponseDTO> checkout(@Valid @RequestBody CheckoutRequestDTO checkoutRequest) {
		OrderResponseDTO order = orderService.checkout(checkoutRequest);
		return new ResponseEntity<>(order, HttpStatus.CREATED);
	}

	// Get all orders for current user
	@GetMapping("/my-orders")
	public ResponseEntity<List<OrderResponseDTO>> getUserOrders() {
		List<OrderResponseDTO> orders = orderService.getUserOrders();
		return ResponseEntity.ok(orders);
	}

	// Get specific order by ID
	@GetMapping("/{orderId}")
	public ResponseEntity<OrderResponseDTO> getOrderById(@PathVariable Long orderId) {
		OrderResponseDTO order = orderService.getOrderById(orderId);
		return ResponseEntity.ok(order);
	}

	// Get all orders - SUPER_ADMIN only
	@GetMapping("/all")
	@PreAuthorize("hasRole('SUPER_ADMIN')")
	public ResponseEntity<List<OrderResponseDTO>> getAllOrders() {
		List<OrderResponseDTO> orders = orderService.getAllOrders();
		return ResponseEntity.ok(orders);
	}

	// Update order status - ADMIN and SUPER_ADMIN only
	@PutMapping("/{orderId}/status")
	@PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
	public ResponseEntity<OrderResponseDTO> updateOrderStatus(@PathVariable Long orderId, @RequestParam String status) {
		OrderResponseDTO order = orderService.updateOrderStatus(orderId, status);
		return ResponseEntity.ok(order);
	}

}
