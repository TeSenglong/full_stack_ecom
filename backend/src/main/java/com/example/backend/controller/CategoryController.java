package com.example.backend.controller;

import com.example.backend.dto.CategoryRequest;
import com.example.backend.dto.CategoryResponse;
import com.example.backend.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/categories")
// Controller class: handles category API requests
public class CategoryController {

	private final CategoryService categoryService;

	// Constructor: creates category controller and initializes its data
	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}

	@GetMapping
	// Getter method: returns the all
	public List<CategoryResponse> getAll() {
		return categoryService.getAll();
	}

	@GetMapping("/{id}")
	// Getter method: returns the by id
	public CategoryResponse getById(@PathVariable Long id) {
		return categoryService.getById(id);
	}

	@PostMapping
	// Method: handles create
	public ResponseEntity<CategoryResponse> create(@Valid @RequestBody CategoryRequest request) {
		CategoryResponse response = categoryService.create(request);
		return ResponseEntity.created(URI.create("/categories/" + response.id())).body(response);
	}

	@PostMapping(value = "/with-image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	// Method: handles create with image
	public ResponseEntity<CategoryResponse> createWithImage(
			@Valid @RequestPart("category") CategoryRequest request,
			@RequestPart("file") MultipartFile file
	) {
		CategoryResponse response = categoryService.createWithImage(request, file);
		return ResponseEntity.created(URI.create("/categories/" + response.id())).body(response);
	}

	@PutMapping("/{id}")
	// Method: handles update
	public CategoryResponse update(@PathVariable Long id, @Valid @RequestBody CategoryRequest request) {
		return categoryService.update(id, request);
	}

	@PutMapping(value = "/{id}/with-image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	// Method: handles update with image
	public CategoryResponse updateWithImage(
			@PathVariable Long id,
			@Valid @RequestPart("category") CategoryRequest request,
			@RequestPart("file") MultipartFile file
	) {
		return categoryService.updateWithImage(id, request, file);
	}

	@DeleteMapping("/{id}")
	// Method: handles delete
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		categoryService.delete(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
}
