package com.ecommerce.demo.common.exception;

import com.ecommerce.demo.common.enums.ErrorCode;

public class UserNotFoundException extends ResourceNotFoundException{

    public UserNotFoundException(String email) {
        super(
            ErrorCode.USER_NOT_FOUND,
            "User with email '%s' not found".formatted(email)
        );
    }

}
