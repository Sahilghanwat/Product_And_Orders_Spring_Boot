package com.product_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.product_management.model.Product;

@Repository
public interface Product_Repository extends JpaRepository<Product, Long> {

	// Find all enabled products
	List<Product> findByEnabledTrue();

	// Find products by category ID
	List<Product> findByCategoryId(Long categoryId);

	// Find enabled products by category ID
	List<Product> findByCategoryIdAndEnabledTrue(Long categoryId);

	// Find products by name containing (search)
	List<Product> findByNameContainingIgnoreCase(String name);

}
