package com.example.backend.dto;

import com.example.backend.model.Category;

// Record: groups the category response data
public record CategoryResponse(Long id, String name, String description, String imageUrl) {

	// Method: converts source data into this response
	public static CategoryResponse from(Category category) {
		return new CategoryResponse(
				category.getId(),
				category.getName(),
				category.getDescription(),
				category.getImageUrl()
		);
	}
}
