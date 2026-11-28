package com.example.backend.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import org.hibernate.annotations.BatchSize;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "orders",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_orders_order_number",
                columnNames = "order_number"
        )
)
// Entity class: represents order data in the database
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_number", nullable = false, updatable = false, length = 64)
    private String orderNumber;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "user_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_orders_user")
    )
    private AppUser user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private OrderStatus status = OrderStatus.PENDING;

    @Column(name = "total_amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;

    @Column(name = "recipient_name", nullable = false, length = 120)
    private String recipientName;

    @Column(name = "recipient_phone", nullable = false, length = 30)
    private String recipientPhone;

    @Column(name = "shipping_address", nullable = false, length = 500)
    private String shippingAddress;

    @Column(name = "payment_method", nullable = false, length = 50)
    private String paymentMethod;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    @BatchSize(size = 50)
    private List<OrderItem> items = new ArrayList<>();

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    // Constructor: creates order and initializes its data
    public Order() {
    }

    // Constructor: creates order and initializes its data
    public Order(String orderNumber, AppUser user, BigDecimal totalAmount,
                 String recipientName, String recipientPhone,
                 String shippingAddress, String paymentMethod) {
        this.orderNumber = orderNumber;
        this.user = user;
        this.totalAmount = totalAmount;
        this.recipientName = recipientName;
        this.recipientPhone = recipientPhone;
        this.shippingAddress = shippingAddress;
        this.paymentMethod = paymentMethod;
        this.status = OrderStatus.PENDING;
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

    // Method: handles add item
    public void addItem(OrderItem item) {
        items.add(item);
        item.setOrder(this);
    }

    // Getter method: returns the id
    public Long getId() {
        return id;
    }

    // Getter method: returns the order number
    public String getOrderNumber() {
        return orderNumber;
    }

    // Getter method: returns the user
    public AppUser getUser() {
        return user;
    }

    // Setter method: updates the user
    public void setUser(AppUser user) {
        this.user = user;
    }

    // Getter method: returns the status
    public OrderStatus getStatus() {
        return status;
    }

    // Setter method: updates the status
    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    // Getter method: returns the total amount
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    // Setter method: updates the total amount
    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    // Getter method: returns the recipient name
    public String getRecipientName() {
        return recipientName;
    }

    // Setter method: updates the recipient name
    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }

    // Getter method: returns the recipient phone
    public String getRecipientPhone() {
        return recipientPhone;
    }

    // Setter method: updates the recipient phone
    public void setRecipientPhone(String recipientPhone) {
        this.recipientPhone = recipientPhone;
    }

    // Getter method: returns the shipping address
    public String getShippingAddress() {
        return shippingAddress;
    }

    // Setter method: updates the shipping address
    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    // Getter method: returns the payment method
    public String getPaymentMethod() {
        return paymentMethod;
    }

    // Setter method: updates the payment method
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    // Getter method: returns the items
    public List<OrderItem> getItems() {
        return items;
    }

    // Setter method: updates the items
    public void setItems(List<OrderItem> items) {
        this.items = items;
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
