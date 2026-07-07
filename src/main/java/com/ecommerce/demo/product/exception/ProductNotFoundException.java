package com.ecommerce.demo.product.exception;

import java.util.UUID;

import com.ecommerce.demo.common.exception.ResourceNotFoundException;

public class ProductNotFoundException extends ResourceNotFoundException {
    
    public ProductNotFoundException(UUID id) {
        super(
            "PRODUCT_NOT_FOUND",
                "Product with id '%s' was not found".formatted(id));
    }

}
