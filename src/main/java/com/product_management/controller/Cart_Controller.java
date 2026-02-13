package com.product_management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.product_management.dto.CartItemDTO;
import com.product_management.dto.CartResponseDTO;
import com.product_management.service.Cart_Service;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cart")
public class Cart_Controller {

	@Autowired
	private Cart_Service cartService;

	// Get user's cart
	@GetMapping
	public ResponseEntity<CartResponseDTO> getCart() {
		CartResponseDTO cart = cartService.getCart();
		return ResponseEntity.ok(cart);
	}

	// Add product to cart
	@PostMapping("/add")
	public ResponseEntity<CartResponseDTO> addToCart(@Valid @RequestBody CartItemDTO cartItemDTO) {
		CartResponseDTO cart = cartService.addToCart(cartItemDTO);
		return ResponseEntity.ok(cart);
	}

	// Update cart item quantity
	@PutMapping("/update/{productId}")
	public ResponseEntity<CartResponseDTO> updateCartItem(@PathVariable Long productId, @RequestParam Integer quantity) {
		CartResponseDTO cart = cartService.updateCartItem(productId, quantity);
		return ResponseEntity.ok(cart);
	}

	// Remove item from cart
	@DeleteMapping("/remove/{productId}")
	public ResponseEntity<CartResponseDTO> removeFromCart(@PathVariable Long productId) {
		CartResponseDTO cart = cartService.removeFromCart(productId);
		return ResponseEntity.ok(cart);
	}

	// Clear cart
	@DeleteMapping("/clear")
	public ResponseEntity<String> clearCart() {
		String message = cartService.clearCart();
		return ResponseEntity.ok(message);
	}

}
