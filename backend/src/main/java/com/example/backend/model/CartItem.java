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
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import java.time.Instant;

@Entity
@Table(
        name = "cart_items",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_cart_items_user_product",
                columnNames = {"user_id", "product_id"}
        )
)
// Entity class: represents cart item data in the database
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "user_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_cart_items_user")
    )
    private AppUser user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "product_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_cart_items_product")
    )
    private Product product;

    @Column(nullable = false)
    private int quantity;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    // Constructor: creates cart item and initializes its data
    public CartItem() {
    }

    // Constructor: creates cart item and initializes its data
    public CartItem(AppUser user, Product product, int quantity) {
        this.user = user;
        this.product = product;
        this.quantity = quantity;
    }

    @PrePersist
    // Method: handles on create
    void onCreate() {
        Instant now = Instant.now();
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    // Method: handles on update
    void onUpdate() {
        updatedAt = Instant.now();
    }

    // Getter method: returns the id
    public Long getId() {
        return id;
    }

    // Getter method: returns the user
    public AppUser getUser() {
        return user;
    }

    // Setter method: updates the user
    public void setUser(AppUser user) {
        this.user = user;
    }

    // Getter method: returns the product
    public Product getProduct() {
        return product;
    }

    // Setter method: updates the product
    public void setProduct(Product product) {
        this.product = product;
    }

    // Getter method: returns the quantity
    public int getQuantity() {
        return quantity;
    }

    // Setter method: updates the quantity
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Getter method: returns the created at
    public Instant getCreatedAt() {
        return createdAt;
    }

    // Getter method: returns the updated at
    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
