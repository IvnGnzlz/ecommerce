package com.ecommerce.demo.common.exception;

import com.ecommerce.demo.common.enums.ErrorCode;

public abstract class BussinessException  extends RuntimeException {

    private final ErrorCode code;

    protected BussinessException(ErrorCode code, String message) {
        super(message);
        this.code = code;
    }

    protected BussinessException(ErrorCode code, String message, Throwable cause) {
        super(message, cause);
        this.code = code;
    }

    public ErrorCode getCode() {
        return code;
    }
}
