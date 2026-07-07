package com.ecommerce.demo.common.exception;

public class ApiException extends RuntimeException {
    
    public ApiException(String message) {
        super(message);
    }
}
