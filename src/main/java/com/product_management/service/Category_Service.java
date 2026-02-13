package com.product_management.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.product_management.dto.CategoryDTO;
import com.product_management.exception.DuplicateResourceException;
import com.product_management.exception.ResourceNotFoundException;
import com.product_management.model.Category;
import com.product_management.repository.Category_Repository;

@Service
public class Category_Service {

	@Autowired
	private Category_Repository categoryRepository;

	// Get all categories
	public List<CategoryDTO> getAllCategories() {
		List<Category> categories = categoryRepository.findAll();
		return categories.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	// Get category by ID
	public CategoryDTO getCategoryById(Long id) {
		Category category = categoryRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
		return convertToDTO(category);
	}

	// Create new category
	public CategoryDTO createCategory(CategoryDTO categoryDTO) {
		// Check if category name already exists
		if (categoryRepository.existsByName(categoryDTO.getName())) {
			throw new DuplicateResourceException("Category already exists with name: " + categoryDTO.getName());
		}

		Category category = new Category();
		category.setName(categoryDTO.getName());
		category.setDescription(categoryDTO.getDescription());

		Category savedCategory = categoryRepository.save(category);
		return convertToDTO(savedCategory);
	}

	// Update category
	public CategoryDTO updateCategory(Long id, CategoryDTO categoryDTO) {
		Category category = categoryRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));

		// Check if new name conflicts with existing category
		if (!category.getName().equals(categoryDTO.getName()) 
				&& categoryRepository.existsByName(categoryDTO.getName())) {
			throw new DuplicateResourceException("Category already exists with name: " + categoryDTO.getName());
		}

		category.setName(categoryDTO.getName());
		category.setDescription(categoryDTO.getDescription());

		Category updatedCategory = categoryRepository.save(category);
		return convertToDTO(updatedCategory);
	}

	// Delete category
	public void deleteCategory(Long id) {
		if (!categoryRepository.existsById(id)) {
			throw new ResourceNotFoundException("Category not found with id: " + id);
		}
		categoryRepository.deleteById(id);
	}

	// Convert Category to CategoryDTO
	private CategoryDTO convertToDTO(Category category) {
		return new CategoryDTO(category.getId(), category.getName(), category.getDescription());
	}

}
