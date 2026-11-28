package com.example.backend.controller;

import com.example.backend.dto.cart.AddToCartRequest;
import com.example.backend.dto.cart.CartItemResponse;
import com.example.backend.dto.cart.CartSummaryResponse;
import com.example.backend.dto.cart.UpdateCartItemRequest;
import com.example.backend.service.CartService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cart")
// Controller class: handles cart API requests
public class CartController {

    private final CartService cartService;

    // Constructor: creates cart controller and initializes its data
    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    // Getter method: returns the cart
    public CartSummaryResponse getCart(@AuthenticationPrincipal Jwt jwt) {
        return cartService.getCart(getUserId(jwt));
    }

    @PostMapping("/items")
    // Method: handles add item
    public ResponseEntity<CartItemResponse> addItem(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody AddToCartRequest request
    ) {
        CartItemResponse response = cartService.addToCart(getUserId(jwt), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/items/{id}")
    // Method: handles update item
    public CartItemResponse updateItem(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable Long id,
            @Valid @RequestBody UpdateCartItemRequest request
    ) {
        return cartService.updateQuantity(getUserId(jwt), id, request.quantity());
    }

    @DeleteMapping("/items/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    // Method: handles remove item
    public void removeItem(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable Long id
    ) {
        cartService.removeItem(getUserId(jwt), id);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    // Method: handles clear cart
    public void clearCart(@AuthenticationPrincipal Jwt jwt) {
        cartService.clearCart(getUserId(jwt));
    }

    // Method: reads the user ID from the authentication token
    private Long getUserId(Jwt jwt) {
        return Long.valueOf(jwt.getSubject());
    }
}
