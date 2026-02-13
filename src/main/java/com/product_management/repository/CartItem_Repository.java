package com.product_management.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.product_management.model.CartItem;

@Repository
public interface CartItem_Repository extends JpaRepository<CartItem, Long> {

	// Find all cart items for a cart
	List<CartItem> findByCartId(Long cartId);

	// Find cart item by cart ID and product ID
	Optional<CartItem> findByCartIdAndProductId(Long cartId, Long productId);

	// Delete all cart items for a cart
	void deleteByCartId(Long cartId);

	// Delete specific cart item by cart ID and product ID
	void deleteByCartIdAndProductId(Long cartId, Long productId);

}
