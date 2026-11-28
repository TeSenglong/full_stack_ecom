package com.example.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import org.hibernate.annotations.BatchSize;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "products")
@BatchSize(size = 50)
// Entity class: represents product data in the database
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 200)
	private String name;

	@Column(nullable = false, unique = true, updatable = false, length = 20)
	private String sku;

	@Column(length = 4000)
	private String description;

	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal price;

	@Column(precision = 12, scale = 2)
	private BigDecimal discountPrice;

	@Column(nullable = false)
	private int stockQuantity;

	@Version
	@ColumnDefault("0")
	@Column(nullable = false)
	private long version;

	@Column(length = 2048)
	private String imageUrl;

	@Column(name = "image_object_key", length = 512)
	private String imageObjectKey;

	@Column(length = 120)
	private String brand;

	@Column(name = "release_date")
	private LocalDate releaseDate;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(
			name = "category_id",
			nullable = false,
			foreignKey = @ForeignKey(name = "fk_products_category")
	)
	private Category category;

	// Constructor: creates product and initializes its data
	public Product() {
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

	// Getter method: returns the sku
	public String getSku() {
		return sku;
	}

	// Setter method: updates the sku
	public void setSku(String sku) {
		this.sku = sku;
	}

	// Getter method: returns the description
	public String getDescription() {
		return description;
	}

	// Setter method: updates the description
	public void setDescription(String description) {
		this.description = description;
	}

	// Getter method: returns the price
	public BigDecimal getPrice() {
		return price;
	}

	// Setter method: updates the price
	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	// Getter method: returns the discount price
	public BigDecimal getDiscountPrice() {
		return discountPrice;
	}

	// Setter method: updates the discount price
	public void setDiscountPrice(BigDecimal discountPrice) {
		this.discountPrice = discountPrice;
	}

	// Getter method: returns the stock quantity
	public int getStockQuantity() {
		return stockQuantity;
	}

	// Setter method: updates the stock quantity
	public void setStockQuantity(int stockQuantity) {
		this.stockQuantity = stockQuantity;
	}

	// Getter method: returns the version
	public long getVersion() {
		return version;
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

	// Getter method: returns the brand
	public String getBrand() {
		return brand;
	}

	// Setter method: updates the brand
	public void setBrand(String brand) {
		this.brand = brand;
	}

	// Getter method: returns the release date
	public LocalDate getReleaseDate() {
		return releaseDate;
	}

	// Setter method: updates the release date
	public void setReleaseDate(LocalDate releaseDate) {
		this.releaseDate = releaseDate;
	}

	// Getter method: returns the category
	public Category getCategory() {
		return category;
	}

	// Setter method: updates the category
	public void setCategory(Category category) {
		this.category = category;
	}
}
