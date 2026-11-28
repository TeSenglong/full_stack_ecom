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

import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
// Entity class: represents order item data in the database
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "order_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_order_items_order")
    )
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "product_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_order_items_product")
    )
    private Product product;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal;

    // Constructor: creates order item and initializes its data
    public OrderItem() {
    }

    // Constructor: creates order item and initializes its data
    public OrderItem(Order order, Product product, int quantity, BigDecimal price, BigDecimal subtotal) {
        this.order = order;
        this.product = product;
        this.quantity = quantity;
        this.price = price;
        this.subtotal = subtotal;
    }

    // Getter method: returns the id
    public Long getId() {
        return id;
    }

    // Getter method: returns the order
    public Order getOrder() {
        return order;
    }

    // Setter method: updates the order
    public void setOrder(Order order) {
        this.order = order;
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

    // Getter method: returns the price
    public BigDecimal getPrice() {
        return price;
    }

    // Setter method: updates the price
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    // Getter method: returns the subtotal
    public BigDecimal getSubtotal() {
        return subtotal;
    }

    // Setter method: updates the subtotal
    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }
}
