package com.product_management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.product_management.model.Category;

@Repository
public interface Category_Repository extends JpaRepository<Category, Long> {

	// Find category by name
	Optional<Category> findByName(String name);

	// Check if category exists by name
	Boolean existsByName(String name);

}
