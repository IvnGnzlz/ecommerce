package com.ecommerce.demo.common.exception;

import java.util.UUID;

import com.ecommerce.demo.common.enums.ErrorCode;


public class ProductNotFoundException extends ResourceNotFoundException{


    public ProductNotFoundException(UUID id) {
        super(
            ErrorCode.PRODUCT_NOT_FOUND,
            "Product with id '%s' not found".formatted(id)
        );
    }

}
