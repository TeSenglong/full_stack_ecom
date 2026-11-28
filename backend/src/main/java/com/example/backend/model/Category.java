package com.example.backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "categories")
// Entity class: represents category data in the database
public class Category {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true, length = 100)
	private String name;

	@Column(length = 1000)
	private String description;

	@Column(name = "image_url", length = 2048)
	private String imageUrl;

	@Column(name = "image_object_key", length = 512)
	private String imageObjectKey;

	@JsonIgnore
	@OneToMany(mappedBy = "category")
	private List<Product> products = new ArrayList<>();

	// Constructor: creates category and initializes its data
	public Category() {
	}

	// Constructor: creates category and initializes its data
	public Category(String name, String description) {
		this.name = name;
		this.description = description;
	}

	// Constructor: creates category and initializes its data
	public Category(String name, String description, String imageUrl) {
		this.name = name;
		this.description = description;
		this.imageUrl = imageUrl;
	}

	// Getter method: returns the id
	public Long getId() {
		return id;
	}

	// Getter method: returns the name
	public String getName() {
		return name;
	}

	// Setter method: updates the name
	public void setName(String name) {
		this.name = name;
	}

	// Getter method: returns the description
	public String getDescription() {
		return description;
	}

	// Setter method: updates the description
	public void setDescription(String description) {
		this.description = description;
	}

	// Getter method: returns the image url
	public String getImageUrl() {
		return imageUrl;
	}

	// Setter method: updates the image url
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	// Getter method: returns the image object key
	public String getImageObjectKey() {
		return imageObjectKey;
	}

	// Setter method: updates the image object key
	public void setImageObjectKey(String imageObjectKey) {
		this.imageObjectKey = imageObjectKey;
	}

	// Getter method: returns the products
	public List<Product> getProducts() {
		return products;
	}
}
