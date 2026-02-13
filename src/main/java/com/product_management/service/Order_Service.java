package com.product_management.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.product_management.dto.AddressDTO;
import com.product_management.dto.CheckoutRequestDTO;
import com.product_management.dto.OrderItemDTO;
import com.product_management.dto.OrderResponseDTO;
import com.product_management.exception.InsufficientInventoryException;
import com.product_management.exception.InvalidOrderException;
import com.product_management.exception.ResourceNotFoundException;
import com.product_management.model.Address;
import com.product_management.model.Cart;
import com.product_management.model.CartItem;
import com.product_management.model.Inventory;
import com.product_management.model.Order;
import com.product_management.model.OrderItem;
import com.product_management.model.User;
import com.product_management.repository.Address_Repository;
import com.product_management.repository.CartItem_Repository;
import com.product_management.repository.Cart_Repository;
import com.product_management.repository.Inventory_Repository;
import com.product_management.repository.OrderItem_Repository;
import com.product_management.repository.Order_Repository;
import com.product_management.repository.User_Repository;


@Service
public class Order_Service {

	@Autowired
	private Order_Repository orderRepository;

	@Autowired
	private OrderItem_Repository orderItemRepository;

	@Autowired
	private Cart_Repository cartRepository;

	@Autowired
	private CartItem_Repository cartItemRepository;

	@Autowired
	private Address_Repository addressRepository;

	@Autowired
	private Inventory_Repository inventoryRepository;

	@Autowired
	private User_Repository userRepository;

	// Checkout and place order
	@Transactional
	public OrderResponseDTO checkout(CheckoutRequestDTO checkoutRequest) {
		User user = getCurrentUser();

		// Get user's cart
		Cart cart = cartRepository.findByUserId(user.getId())
				.orElseThrow(() -> new InvalidOrderException("Cart not found"));

		// Get cart items
		List<CartItem> cartItems = cartItemRepository.findByCartId(cart.getId());

		if (cartItems.isEmpty()) {
			throw new InvalidOrderException("Cart is empty. Please add items before checkout");
		}

		// Validate address belongs to user
		Address address = addressRepository.findByIdAndUserId(checkoutRequest.getAddressId(), user.getId());
		if (address == null) {
			throw new InvalidOrderException("Invalid address. Please select a valid delivery address");
		}

		// Validate inventory for all items
		for (CartItem cartItem : cartItems) {
			Inventory inventory = inventoryRepository.findByProductId(cartItem.getProduct().getId())
					.orElseThrow(() -> new ResourceNotFoundException("Inventory not found for product: " + cartItem.getProduct().getName()));

			if (!cartItem.getProduct().getEnabled()) {
				throw new InvalidOrderException("Product not available: " + cartItem.getProduct().getName());
			}

			if (inventory.getQuantity() < cartItem.getQuantity()) {
				throw new InsufficientInventoryException(
						"Insufficient stock for " + cartItem.getProduct().getName() 
						+ ". Available: " + inventory.getQuantity() 
						+ ", Requested: " + cartItem.getQuantity());
			}
		}

		// Calculate total amount
		BigDecimal totalAmount = cartItems.stream()
				.map(item -> item.getProduct().getPrice().multiply(new BigDecimal(item.getQuantity())))
				.reduce(BigDecimal.ZERO, BigDecimal::add);

		// Create order
		Order order = new Order();
		order.setUser(user);
		order.setAddress(address);
		order.setTotalAmount(totalAmount);
		order.setStatus("PENDING");

		Order savedOrder = orderRepository.save(order);

		// Create order items and reduce inventory
		for (CartItem cartItem : cartItems) {
			// Create order item
			OrderItem orderItem = new OrderItem();
			orderItem.setOrder(savedOrder);
			orderItem.setProduct(cartItem.getProduct());
			orderItem.setQuantity(cartItem.getQuantity());
			orderItem.setPrice(cartItem.getProduct().getPrice());
			orderItemRepository.save(orderItem);

			// Reduce inventory
			Inventory inventory = inventoryRepository.findByProductId(cartItem.getProduct().getId()).get();
			inventory.setQuantity(inventory.getQuantity() - cartItem.getQuantity());
			inventoryRepository.save(inventory);
		}

		// Clear cart after successful order
		cartItemRepository.deleteByCartId(cart.getId());

		return convertToDTO(savedOrder);
	}

	// Get all orders for current user
	public List<OrderResponseDTO> getUserOrders() {
		User user = getCurrentUser();
		List<Order> orders = orderRepository.findByUserId(user.getId());
		return orders.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	// Get order by ID
	public OrderResponseDTO getOrderById(Long orderId) {
		User user = getCurrentUser();
		Order order = orderRepository.findById(orderId)
				.orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));

		// Ensure order belongs to current user (security check)
		if (!order.getUser().getId().equals(user.getId())) {
			throw new ResourceNotFoundException("Order not found with id: " + orderId);
		}

		return convertToDTO(order);
	}

	// Get all orders (SUPER_ADMIN only)
	public List<OrderResponseDTO> getAllOrders() {
		List<Order> orders = orderRepository.findAll();
		return orders.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	// Update order status (ADMIN/SUPER_ADMIN)
	@Transactional
	public OrderResponseDTO updateOrderStatus(Long orderId, String status) {
		Order order = orderRepository.findById(orderId)
				.orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));

		// Validate status
		List<String> validStatuses = List.of("PENDING", "CONFIRMED", "SHIPPED", "DELIVERED", "CANCELLED");
		if (!validStatuses.contains(status)) {
			throw new InvalidOrderException("Invalid status. Valid values: " + String.join(", ", validStatuses));
		}

		order.setStatus(status);
		Order updatedOrder = orderRepository.save(order);

		return convertToDTO(updatedOrder);
	}

	// Get current logged in user
	private User getCurrentUser() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String username = authentication.getName();
		return userRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));
	}

	// Convert Order to OrderResponseDTO
	private OrderResponseDTO convertToDTO(Order order) {
		OrderResponseDTO dto = new OrderResponseDTO();
		dto.setOrderId(order.getId());
		dto.setStatus(order.getStatus());
		dto.setTotalAmount(order.getTotalAmount());
		dto.setOrderDate(order.getOrderDate());

		// Convert address
		Address address = order.getAddress();
		AddressDTO addressDTO = new AddressDTO(address.getId(), address.getStreet(), address.getCity(),
				address.getState(), address.getZipCode(), address.getCountry());
		dto.setDeliveryAddress(addressDTO);

		// Get order items
		List<OrderItem> orderItems = orderItemRepository.findByOrderId(order.getId());
		List<OrderItemDTO> itemDTOs = orderItems.stream().map(item -> {
			OrderItemDTO itemDTO = new OrderItemDTO();
			itemDTO.setId(item.getId());
			itemDTO.setProductId(item.getProduct().getId());
			itemDTO.setProductName(item.getProduct().getName());
			itemDTO.setQuantity(item.getQuantity());
			itemDTO.setPrice(item.getPrice());
			itemDTO.setSubtotal(item.getPrice().multiply(new BigDecimal(item.getQuantity())));
			return itemDTO;
		}).collect(Collectors.toList());

		dto.setItems(itemDTOs);

		return dto;
	}

}
