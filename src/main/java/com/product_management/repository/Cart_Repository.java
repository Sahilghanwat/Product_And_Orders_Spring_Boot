package com.product_management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.product_management.model.Cart;

@Repository
public interface Cart_Repository extends JpaRepository<Cart, Long> {

	// Find cart by user ID
	Optional<Cart> findByUserId(Long userId);

	// Delete cart by user ID
	void deleteByUserId(Long userId);

}
