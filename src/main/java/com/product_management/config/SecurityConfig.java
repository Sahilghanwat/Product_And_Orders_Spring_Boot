package com.product_management.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.product_management.security.JwtAuthenticationFilter;


@Configuration
@EnableWebSecurity
@EnableMethodSecurity  // Enables @PreAuthorize annotations in controllers
public class SecurityConfig {

	@Autowired
	private JwtAuthenticationFilter jwtAuthenticationFilter;

	@Bean
	static PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}


	@Bean
	AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
		return configuration.getAuthenticationManager();
	}


	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		
		http.csrf(csrf -> csrf.disable())
			.authorizeHttpRequests(authorize -> {
				authorize.requestMatchers("/api/auth/**").permitAll();
				// Product viewing - all authenticated users
				authorize.requestMatchers(HttpMethod.GET, "/api/products/**").authenticated();
				authorize.requestMatchers(HttpMethod.GET, "/api/categories/**").authenticated();
				// Cart operations - authenticated users
				authorize.requestMatchers("/api/cart/**").authenticated();
				authorize.requestMatchers("/api/addresses/**").authenticated();
				authorize.requestMatchers("/api/orders/**").authenticated();
				// Product management - ADMIN and SUPER_ADMIN only
				authorize.requestMatchers(HttpMethod.POST, "/api/products/**").hasAnyRole("ADMIN", "SUPER_ADMIN");
				authorize.requestMatchers(HttpMethod.PUT, "/api/products/**").hasAnyRole("ADMIN", "SUPER_ADMIN");
				authorize.requestMatchers(HttpMethod.DELETE, "/api/products/**").hasAnyRole("ADMIN", "SUPER_ADMIN");
				// Category management - ADMIN and SUPER_ADMIN only
				authorize.requestMatchers(HttpMethod.POST, "/api/categories/**").hasAnyRole("ADMIN", "SUPER_ADMIN");
				authorize.requestMatchers(HttpMethod.PUT, "/api/categories/**").hasAnyRole("ADMIN", "SUPER_ADMIN");
				authorize.requestMatchers(HttpMethod.DELETE, "/api/categories/**").hasAnyRole("ADMIN", "SUPER_ADMIN");
				// User and role management - SUPER_ADMIN only
				authorize.requestMatchers("/api/users/**").hasRole("SUPER_ADMIN");
				authorize.requestMatchers("/api/admin/**").hasRole("SUPER_ADMIN");
				// All other requests need authentication
				authorize.anyRequest().authenticated();
			}).sessionManagement(session -> 
				session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
			)

			.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
		
		return http.build();
	}

}
