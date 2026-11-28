package com.example.backend.dto;

import java.util.List;

// Record: groups the product catalog response data
public record ProductCatalogResponse(
		PageResponse<ProductResponse> products,
		List<String> categories
) {
}
