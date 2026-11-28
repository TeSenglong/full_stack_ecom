package com.example.backend.repository;

import com.example.backend.model.CartItem;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

// Interface: defines the cart item repository operations
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    @EntityGraph(attributePaths = {"product"})
    // Query method: finds by user id order by created at asc
    List<CartItem> findByUserIdOrderByCreatedAtAsc(Long userId);

    @EntityGraph(attributePaths = {"product"})
    // Query method: finds by id and user id
    Optional<CartItem> findByIdAndUserId(Long id, Long userId);

    // Query method: finds by user id and product id
    Optional<CartItem> findByUserIdAndProductId(Long userId, Long productId);

    // Method: deletes records by user id
    void deleteByUserId(Long userId);

    // Method: deletes records by id and user id
    void deleteByIdAndUserId(Long id, Long userId);

    // Method: handles count by user id
    long countByUserId(Long userId);
}
