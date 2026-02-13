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

import com.product_management.dto.ProductRequestDTO;
import com.product_management.dto.ProductResponseDTO;
import com.product_management.service.Product_Service;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class Product_Controller {

	@Autowired
	private Product_Service productService;

	// Get all enabled products - accessible to all authenticated users
	@GetMapping
	public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
		List<ProductResponseDTO> products = productService.getAllEnabledProducts();
		return ResponseEntity.ok(products);
	}

	// Get all products including disabled - ADMIN and SUPER_ADMIN only
	@GetMapping("/all")
	@PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
	public ResponseEntity<List<ProductResponseDTO>> getAllProductsAdmin() {
		List<ProductResponseDTO> products = productService.getAllProducts();
		return ResponseEntity.ok(products);
	}

	// Get product by ID
	@GetMapping("/{id}")
	public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable Long id) {
		ProductResponseDTO product = productService.getProductById(id);
		return ResponseEntity.ok(product);
	}

	// Get products by category
	@GetMapping("/category/{categoryId}")
	public ResponseEntity<List<ProductResponseDTO>> getProductsByCategory(@PathVariable Long categoryId) {
		List<ProductResponseDTO> products = productService.getProductsByCategory(categoryId);
		return ResponseEntity.ok(products);
	}

	// Search products by name
	@GetMapping("/search")
	public ResponseEntity<List<ProductResponseDTO>> searchProducts(@RequestParam String keyword) {
		List<ProductResponseDTO> products = productService.searchProducts(keyword);
		return ResponseEntity.ok(products);
	}

	// Create product - ADMIN and SUPER_ADMIN only
	@PostMapping
	@PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
	public ResponseEntity<ProductResponseDTO> createProduct(@Valid @RequestBody ProductRequestDTO productDTO) {
		ProductResponseDTO createdProduct = productService.createProduct(productDTO);
		return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
	}

	// Update product - ADMIN and SUPER_ADMIN only
	@PutMapping("/{id}")
	@PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
	public ResponseEntity<ProductResponseDTO> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequestDTO productDTO) {
		ProductResponseDTO updatedProduct = productService.updateProduct(id, productDTO);
		return ResponseEntity.ok(updatedProduct);
	}

	// Enable/Disable product - ADMIN and SUPER_ADMIN only
	@PutMapping("/{id}/toggle-status")
	@PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
	public ResponseEntity<ProductResponseDTO> toggleProductStatus(@PathVariable Long id) {
		ProductResponseDTO product = productService.toggleProductStatus(id);
		return ResponseEntity.ok(product);
	}

	// Update inventory - ADMIN and SUPER_ADMIN only
	@PutMapping("/{id}/inventory")
	@PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
	public ResponseEntity<String> updateInventory(@PathVariable Long id, @RequestParam Integer quantity) {
		String message = productService.updateInventory(id, quantity);
		return ResponseEntity.ok(message);
	}

}
