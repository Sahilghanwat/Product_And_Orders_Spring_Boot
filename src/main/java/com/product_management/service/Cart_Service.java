package com.product_management.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.product_management.dto.CartItemDTO;
import com.product_management.dto.CartResponseDTO;
import com.product_management.exception.InsufficientInventoryException;
import com.product_management.exception.ResourceNotFoundException;
import com.product_management.model.Cart;
import com.product_management.model.CartItem;
import com.product_management.model.Inventory;
import com.product_management.model.Product;
import com.product_management.model.User;
import com.product_management.repository.CartItem_Repository;
import com.product_management.repository.Cart_Repository;
import com.product_management.repository.Inventory_Repository;
import com.product_management.repository.Product_Repository;
import com.product_management.repository.User_Repository;

@Service
public class Cart_Service {

	@Autowired
	private Cart_Repository cartRepository;

	@Autowired
	private CartItem_Repository cartItemRepository;

	@Autowired
	private Product_Repository productRepository;

	@Autowired
	private Inventory_Repository inventoryRepository;

	@Autowired
	private User_Repository userRepository;

	// Get user's cart
	public CartResponseDTO getCart() {
		User user = getCurrentUser();
		Cart cart = getOrCreateCart(user);
		return buildCartResponse(cart);
	}

	// Add product to cart
	@Transactional
	public CartResponseDTO addToCart(CartItemDTO cartItemDTO) {
		User user = getCurrentUser();
		Cart cart = getOrCreateCart(user);

		// Validate product
		Product product = productRepository.findById(cartItemDTO.getProductId())
				.orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + cartItemDTO.getProductId()));

		if (!product.getEnabled()) {
			throw new ResourceNotFoundException("Product is not available");
		}

		// Check inventory
		Inventory inventory = inventoryRepository.findByProductId(product.getId())
				.orElseThrow(() -> new ResourceNotFoundException("Inventory not found for product"));

		if (inventory.getQuantity() < cartItemDTO.getQuantity()) {
			throw new InsufficientInventoryException(
					"Only " + inventory.getQuantity() + " units available, requested: " + cartItemDTO.getQuantity());
		}

		// Check if product already in cart
		CartItem existingCartItem = cartItemRepository.findByCartIdAndProductId(cart.getId(), product.getId())
				.orElse(null);

		if (existingCartItem != null) {
			// Update quantity
			int newQuantity = existingCartItem.getQuantity() + cartItemDTO.getQuantity();
			
			if (inventory.getQuantity() < newQuantity) {
				throw new InsufficientInventoryException(
						"Only " + inventory.getQuantity() + " units available, you have " 
						+ existingCartItem.getQuantity() + " in cart, cannot add " + cartItemDTO.getQuantity() + " more");
			}
			
			existingCartItem.setQuantity(newQuantity);
			cartItemRepository.save(existingCartItem);
		} else {
			// Add new cart item
			CartItem cartItem = new CartItem();
			cartItem.setCart(cart);
			cartItem.setProduct(product);
			cartItem.setQuantity(cartItemDTO.getQuantity());
			cartItemRepository.save(cartItem);
		}

		return buildCartResponse(cart);
	}

	// Update cart item quantity
	@Transactional
	public CartResponseDTO updateCartItem(Long productId, Integer quantity) {
		User user = getCurrentUser();
		Cart cart = getOrCreateCart(user);

		CartItem cartItem = cartItemRepository.findByCartIdAndProductId(cart.getId(), productId)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found in cart"));

		// Check inventory
		Inventory inventory = inventoryRepository.findByProductId(productId)
				.orElseThrow(() -> new ResourceNotFoundException("Inventory not found"));

		if (inventory.getQuantity() < quantity) {
			throw new InsufficientInventoryException(
					"Only " + inventory.getQuantity() + " units available, requested: " + quantity);
		}

		cartItem.setQuantity(quantity);
		cartItemRepository.save(cartItem);

		return buildCartResponse(cart);
	}

	// Remove item from cart
	@Transactional
	public CartResponseDTO removeFromCart(Long productId) {
		User user = getCurrentUser();
		Cart cart = getOrCreateCart(user);

		cartItemRepository.deleteByCartIdAndProductId(cart.getId(), productId);

		return buildCartResponse(cart);
	}

	// Clear cart
	@Transactional
	public String clearCart() {
		User user = getCurrentUser();
		Cart cart = getOrCreateCart(user);

		cartItemRepository.deleteByCartId(cart.getId());

		return "Cart cleared successfully";
	}

	// Get or create cart for user
	private Cart getOrCreateCart(User user) {
		return cartRepository.findByUserId(user.getId()).orElseGet(() -> {
			Cart newCart = new Cart();
			newCart.setUser(user);
			return cartRepository.save(newCart);
		});
	}

	// Build cart response with items
	private CartResponseDTO buildCartResponse(Cart cart) {
		List<CartItem> cartItems = cartItemRepository.findByCartId(cart.getId());

		List<CartItemDTO> itemDTOs = cartItems.stream().map(item -> {
			CartItemDTO dto = new CartItemDTO();
			dto.setId(item.getId());
			dto.setProductId(item.getProduct().getId());
			dto.setProductName(item.getProduct().getName());
			dto.setProductPrice(item.getProduct().getPrice());
			dto.setQuantity(item.getQuantity());
			dto.setSubtotal(item.getProduct().getPrice().multiply(new BigDecimal(item.getQuantity())));
			return dto;
		}).collect(Collectors.toList());

		BigDecimal totalAmount = itemDTOs.stream()
				.map(CartItemDTO::getSubtotal)
				.reduce(BigDecimal.ZERO, BigDecimal::add);

		Integer totalItems = itemDTOs.stream()
				.map(CartItemDTO::getQuantity)
				.reduce(0, Integer::sum);

		return new CartResponseDTO(cart.getId(), itemDTOs, totalItems, totalAmount);
	}

	// Get current logged in user
	private User getCurrentUser() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String username = authentication.getName();
		return userRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));
	}

}
