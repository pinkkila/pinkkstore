package com.pinkkstore.storeapi.exception;

import lombok.Getter;

import java.net.URI;

public enum ErrorType {
    ACCOUNT_NOT_FOUND("account-not-found", "Account Not Found"),
    CART_NOT_FOUND("cart-not-found", "Cart Not Found"),
    CATEGORY_NOT_FOUND("category-not-found", "Category Not Found"),
    ORDER_NOT_FOUND("order-not-found", "Order Not Found"),
    PRODUCT_NOT_FOUND("product-not-found", "Product Not Found");
    
    private static final String BASE_URN = "urn:room-reservation-api:";
    private final String slug;
    @Getter
    private final String title;
    
    ErrorType(String slug, String title) {
        this.slug = slug;
        this.title = title;
    }
    
    public URI toUrn() {
        return URI.create(BASE_URN + slug);
    }
    
}
