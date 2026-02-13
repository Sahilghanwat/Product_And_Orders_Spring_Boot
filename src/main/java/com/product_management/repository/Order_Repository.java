package com.product_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.product_management.model.Order;

@Repository
public interface Order_Repository extends JpaRepository<Order, Long> {

	// Find all orders for a user
	List<Order> findByUserId(Long userId);

	// Find orders by status
	List<Order> findByStatus(String status);

	// Find user's orders by status
	List<Order> findByUserIdAndStatus(Long userId, String status);

}
