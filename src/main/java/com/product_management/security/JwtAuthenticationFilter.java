package com.product_management.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	@Autowired
	private JwtTokenProvider jwtTokenProvider;

	@Autowired
	private CustomUserDetailsService customUserDetailsService;

	@Override
	protected void doFilterInternal(
			HttpServletRequest request,
			HttpServletResponse response,
			FilterChain filterChain) throws ServletException, IOException {

		try {
			// Step 1: Extract JWT token from request header
			String token = getTokenFromRequest(request);

			// Step 2: Validate token and extract username
			if (StringUtils.hasText(token) && jwtTokenProvider.validateToken(token)) {
				
				// Step 3: Get username from token
				String username = jwtTokenProvider.getUsernameFromToken(token);

				// Step 4: Load user details from database
				UserDetails userDetails = customUserDetailsService.loadUserByUsername(username);

				// Step 5: Create authentication object
				UsernamePasswordAuthenticationToken authentication = 
						new UsernamePasswordAuthenticationToken(
								userDetails,
								null,
								userDetails.getAuthorities()
						);

				// Step 6: Set additional details
				authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

				// Step 7: Set authentication in SecurityContext
				// This tells Spring Security that user is authenticated
				SecurityContextHolder.getContext().setAuthentication(authentication);
			}

		} catch (Exception ex) {
			// If any error occurs, log it but don't stop the request
			logger.error("Could not set user authentication in security context", ex);
		}

		// Continue with the filter chain (proceed to controller)
		filterChain.doFilter(request, response);
	}


	private String getTokenFromRequest(HttpServletRequest request) {
		
		// Get Authorization header
		String bearerToken = request.getHeader("Authorization");

		// Check if header exists and starts with "Bearer "
		if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
			// Remove "Bearer " prefix and return token
			return bearerToken.substring(7);
		}

		return null;
	}

}
