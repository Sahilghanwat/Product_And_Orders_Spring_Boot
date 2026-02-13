package com.product_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.product_management.model.Address;

@Repository
public interface Address_Repository extends JpaRepository<Address, Long> {

	// Find all addresses for a user
	List<Address> findByUserId(Long userId);

	// Find address by ID and user ID 
	Address findByIdAndUserId(Long id, Long userId);

}
