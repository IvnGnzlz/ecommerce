package com.ecommerce.demo.common.exception;

import com.ecommerce.demo.common.enums.ErrorCode;

public abstract class IntegrationException extends BussinessException {

    protected IntegrationException(ErrorCode code, String message) {
        super(code, message);
    }

    protected IntegrationException(ErrorCode code, String message, Throwable cause) {
        super(code, message, cause);
    }

}
