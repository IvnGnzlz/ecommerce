package com.ecommerce.demo.common.exception;

import com.ecommerce.demo.common.enums.ErrorCode;

public class PaymentException extends IntegrationException{

    protected PaymentException(String message) {
        super(ErrorCode.PAYMENT_ERROR, message);
    }

    public PaymentException(String message, Throwable cause) {
        super(ErrorCode.PAYMENT_ERROR, message, cause);
    }

}

