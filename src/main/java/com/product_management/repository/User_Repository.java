package com.product_management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.product_management.model.User;

@Repository
public interface User_Repository extends JpaRepository<User, Long> {


	Optional<User> findByUsername(String username);


	Optional<User> findByEmail(String email);

	Boolean existsByUsername(String username);

	Boolean existsByEmail(String email);

}
