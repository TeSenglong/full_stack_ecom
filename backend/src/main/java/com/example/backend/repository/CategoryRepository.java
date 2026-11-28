package com.example.backend.repository;

import com.example.backend.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

// Interface: defines the category repository operations
public interface CategoryRepository extends JpaRepository<Category, Long> {

	// Boolean method: checks for a match by name ignore case
	boolean existsByNameIgnoreCase(String name);

	// Boolean method: checks for a match by name ignore case and id not
	boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);
}
