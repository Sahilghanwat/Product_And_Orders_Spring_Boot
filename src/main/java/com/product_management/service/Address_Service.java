package com.product_management.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.product_management.dto.AddressDTO;
import com.product_management.exception.ResourceNotFoundException;
import com.product_management.model.Address;
import com.product_management.model.User;
import com.product_management.repository.Address_Repository;
import com.product_management.repository.User_Repository;

@Service
public class Address_Service {

	@Autowired
	private Address_Repository addressRepository;

	@Autowired
	private User_Repository userRepository;

	// Get all addresses for current user
	public List<AddressDTO> getUserAddresses() {
		User user = getCurrentUser();
		List<Address> addresses = addressRepository.findByUserId(user.getId());
		return addresses.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	// Get address by ID
	public AddressDTO getAddressById(Long id) {
		User user = getCurrentUser();
		Address address = addressRepository.findByIdAndUserId(id, user.getId());
		
		if (address == null) {
			throw new ResourceNotFoundException("Address not found with id: " + id);
		}
		
		return convertToDTO(address);
	}

	// Add new address
	public AddressDTO addAddress(AddressDTO addressDTO) {
		User user = getCurrentUser();

		Address address = new Address();
		address.setUser(user);
		address.setStreet(addressDTO.getStreet());
		address.setCity(addressDTO.getCity());
		address.setState(addressDTO.getState());
		address.setZipCode(addressDTO.getZipCode());
		address.setCountry(addressDTO.getCountry());

		Address savedAddress = addressRepository.save(address);
		return convertToDTO(savedAddress);
	}

	// Update address
	public AddressDTO updateAddress(Long id, AddressDTO addressDTO) {
		User user = getCurrentUser();
		Address address = addressRepository.findByIdAndUserId(id, user.getId());
		
		if (address == null) {
			throw new ResourceNotFoundException("Address not found with id: " + id);
		}

		address.setStreet(addressDTO.getStreet());
		address.setCity(addressDTO.getCity());
		address.setState(addressDTO.getState());
		address.setZipCode(addressDTO.getZipCode());
		address.setCountry(addressDTO.getCountry());

		Address updatedAddress = addressRepository.save(address);
		return convertToDTO(updatedAddress);
	}

	// Delete address
	public void deleteAddress(Long id) {
		User user = getCurrentUser();
		Address address = addressRepository.findByIdAndUserId(id, user.getId());
		
		if (address == null) {
			throw new ResourceNotFoundException("Address not found with id: " + id);
		}
		
		addressRepository.deleteById(id);
	}

	// Get current logged in user
	private User getCurrentUser() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String username = authentication.getName();
		return userRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));
	}

	// Convert Address to AddressDTO
	private AddressDTO convertToDTO(Address address) {
		return new AddressDTO(address.getId(), address.getStreet(), address.getCity(), address.getState(),
				address.getZipCode(), address.getCountry());
	}

}
