package com.ecommerce.demo.common.enums;

public enum ErrorCode {

    // Resource errors
    PRODUCT_NOT_FOUND,
    USER_NOT_FOUND,
    ORDER_NOT_FOUND,

    // Validation
    VALIDATION_ERROR,

    // Integration
    STORAGE_ERROR,
    PAYMENT_ERROR,

    // Security
    UNAUTHORIZED,
    FORBIDDEN,

    // Internal
    INTERNAL_ERROR

}