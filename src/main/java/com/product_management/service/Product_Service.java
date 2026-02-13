package com.product_management.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.product_management.dto.ProductRequestDTO;
import com.product_management.dto.ProductResponseDTO;
import com.product_management.exception.ResourceNotFoundException;
import com.product_management.model.Category;
import com.product_management.model.Inventory;
import com.product_management.model.Product;
import com.product_management.repository.Category_Repository;
import com.product_management.repository.Inventory_Repository;
import com.product_management.repository.Product_Repository;

@Service
public class Product_Service {

	@Autowired
	private Product_Repository productRepository;

	@Autowired
	private Category_Repository categoryRepository;

	@Autowired
	private Inventory_Repository inventoryRepository;

	// Get all enabled products
	public List<ProductResponseDTO> getAllEnabledProducts() {
		List<Product> products = productRepository.findByEnabledTrue();
		return products.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	// Get all products (for admin)
	public List<ProductResponseDTO> getAllProducts() {
		List<Product> products = productRepository.findAll();
		return products.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	// Get product by ID
	public ProductResponseDTO getProductById(Long id) {
		Product product = productRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
		return convertToDTO(product);
	}

	// Get products by category
	public List<ProductResponseDTO> getProductsByCategory(Long categoryId) {
		List<Product> products = productRepository.findByCategoryIdAndEnabledTrue(categoryId);
		return products.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	// Search products by name
	public List<ProductResponseDTO> searchProducts(String keyword) {
		List<Product> products = productRepository.findByNameContainingIgnoreCase(keyword);
		return products.stream().filter(Product::getEnabled).map(this::convertToDTO).collect(Collectors.toList());
	}

	// Create new product with inventory
	@Transactional
	public ProductResponseDTO createProduct(ProductRequestDTO productDTO) {
		// Validate category exists
		Category category = categoryRepository.findById(productDTO.getCategoryId())
				.orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + productDTO.getCategoryId()));

		// Create product
		Product product = new Product();
		product.setName(productDTO.getName());
		product.setDescription(productDTO.getDescription());
		product.setPrice(productDTO.getPrice());
		product.setCategory(category);
		product.setEnabled(true);

		Product savedProduct = productRepository.save(product);

		// Create inventory for product
		Inventory inventory = new Inventory();
		inventory.setProduct(savedProduct);
		inventory.setQuantity(productDTO.getInitialStock() != null ? productDTO.getInitialStock() : 0);
		inventoryRepository.save(inventory);

		return convertToDTO(savedProduct);
	}

	// Update product
	@Transactional
	public ProductResponseDTO updateProduct(Long id, ProductRequestDTO productDTO) {
		Product product = productRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

		// Validate category exists
		Category category = categoryRepository.findById(productDTO.getCategoryId())
				.orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + productDTO.getCategoryId()));

		product.setName(productDTO.getName());
		product.setDescription(productDTO.getDescription());
		product.setPrice(productDTO.getPrice());
		product.setCategory(category);

		Product updatedProduct = productRepository.save(product);
		return convertToDTO(updatedProduct);
	}

	// Enable/Disable product
	@Transactional
	public ProductResponseDTO toggleProductStatus(Long id) {
		Product product = productRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

		product.setEnabled(!product.getEnabled());
		Product updatedProduct = productRepository.save(product);
		return convertToDTO(updatedProduct);
	}

	// Update inventory
	@Transactional
	public String updateInventory(Long productId, Integer quantity) {
		Product product = productRepository.findById(productId)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));

		Inventory inventory = inventoryRepository.findByProductId(productId)
				.orElseThrow(() -> new ResourceNotFoundException("Inventory not found for product id: " + productId));

		inventory.setQuantity(quantity);
		inventoryRepository.save(inventory);

		return "Inventory updated successfully. Current stock: " + quantity;
	}

	// Convert Product to ProductResponseDTO
	private ProductResponseDTO convertToDTO(Product product) {
		ProductResponseDTO dto = new ProductResponseDTO();
		dto.setId(product.getId());
		dto.setName(product.getName());
		dto.setDescription(product.getDescription());
		dto.setPrice(product.getPrice());
		dto.setEnabled(product.getEnabled());

		if (product.getCategory() != null) {
			dto.setCategoryId(product.getCategory().getId());
			dto.setCategoryName(product.getCategory().getName());
		}

		// Get inventory info
		Inventory inventory = inventoryRepository.findByProductId(product.getId()).orElse(null);
		if (inventory != null) {
			dto.setAvailableStock(inventory.getQuantity());
			dto.setInStock(inventory.getQuantity() > 0);
		} else {
			dto.setAvailableStock(0);
			dto.setInStock(false);
		}

		return dto;
	}

}
