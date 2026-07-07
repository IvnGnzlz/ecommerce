package com.ecommerce.demo.common.exception;

import com.ecommerce.demo.common.enums.ErrorCode;

public abstract class ResourceNotFoundException extends BussinessException{

    protected ResourceNotFoundException(ErrorCode code, String message) {
        super(code, message);
    }
}
