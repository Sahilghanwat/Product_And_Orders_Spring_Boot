package com.product_management.security;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.product_management.model.User;
import com.product_management.repository.User_Repository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	@Autowired
	private User_Repository userRepository;


	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		// Find user in database
		User user = userRepository.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));

		// Convert roles to GrantedAuthority
		// Spring Security uses GrantedAuthority to check permissions
		Set<GrantedAuthority> authorities = user.getRoles()
				.stream()
				.map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName()))
				.collect(Collectors.toSet());

		// Return Spring Security's User object (implements UserDetails)
		// This is NOT our User entity, it's Spring Security's User class
		return new org.springframework.security.core.userdetails.User(
				user.getUsername(),
				user.getPassword(),
				user.getEnabled(),
				true,  // accountNonExpired
				true,  // credentialsNonExpired
				true,  // accountNonLocked
				authorities
		);
	}

}
