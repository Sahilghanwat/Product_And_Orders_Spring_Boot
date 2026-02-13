package com.product_management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.product_management.model.Inventory;

@Repository
public interface Inventory_Repository extends JpaRepository<Inventory, Long> {

	// Find inventory by product ID
	Optional<Inventory> findByProductId(Long productId);

	// Delete inventory by product ID
	void deleteByProductId(Long productId);

}
