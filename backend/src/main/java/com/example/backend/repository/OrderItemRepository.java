package com.example.backend.repository;

import com.example.backend.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Interface: defines the order item repository operations
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    // Query method: finds by order id
    List<OrderItem> findByOrderId(Long orderId);
}
