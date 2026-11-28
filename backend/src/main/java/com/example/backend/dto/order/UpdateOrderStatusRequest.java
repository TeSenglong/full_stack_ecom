package com.example.backend.dto.order;

import com.example.backend.model.OrderStatus;
import jakarta.validation.constraints.NotNull;

// Record: groups the update order status request data
public record UpdateOrderStatusRequest(
        @NotNull(message = "Order status is required")
        OrderStatus status
) {
}
