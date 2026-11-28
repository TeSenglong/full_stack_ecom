package com.example.backend.config;

// Class: manages shopping limits behavior
public final class ShoppingLimits {

    public static final int MAX_QUANTITY_PER_PRODUCT = 10;
    public static final int MAX_DISTINCT_CART_ITEMS = 20;
    public static final int MAX_TOTAL_ITEMS_PER_ORDER = 50;

    // Constructor: creates shopping limits and initializes its data
    private ShoppingLimits() {
    }
}
