package com.product_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.product_management.dto.AddressDTO;
import com.product_management.service.Address_Service;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/addresses")
public class Address_Controller {

	@Autowired
	private Address_Service addressService;

	// Get all addresses for current user
	@GetMapping
	public ResponseEntity<List<AddressDTO>> getUserAddresses() {
		List<AddressDTO> addresses = addressService.getUserAddresses();
		return ResponseEntity.ok(addresses);
	}

	// Get address by ID
	@GetMapping("/{id}")
	public ResponseEntity<AddressDTO> getAddressById(@PathVariable Long id) {
		AddressDTO address = addressService.getAddressById(id);
		return ResponseEntity.ok(address);
	}

	// Add new address
	@PostMapping
	public ResponseEntity<AddressDTO> addAddress(@Valid @RequestBody AddressDTO addressDTO) {
		AddressDTO createdAddress = addressService.addAddress(addressDTO);
		return new ResponseEntity<>(createdAddress, HttpStatus.CREATED);
	}

	// Update address
	@PutMapping("/{id}")
	public ResponseEntity<AddressDTO> updateAddress(@PathVariable Long id, @Valid @RequestBody AddressDTO addressDTO) {
		AddressDTO updatedAddress = addressService.updateAddress(id, addressDTO);
		return ResponseEntity.ok(updatedAddress);
	}

	// Delete address
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteAddress(@PathVariable Long id) {
		addressService.deleteAddress(id);
		return ResponseEntity.ok("Address deleted successfully");
	}

}
