package com.product_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.product_management.model.OrderItem;

@Repository
public interface OrderItem_Repository extends JpaRepository<OrderItem, Long> {

	// Find all order items for an order
	List<OrderItem> findByOrderId(Long orderId);

}
