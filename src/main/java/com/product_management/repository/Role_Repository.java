package com.product_management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.product_management.model.Role;

@Repository
public interface Role_Repository extends JpaRepository<Role, Long> {

	Optional<Role> findByName(String name);
	

	Boolean existsByName(String name);

}
