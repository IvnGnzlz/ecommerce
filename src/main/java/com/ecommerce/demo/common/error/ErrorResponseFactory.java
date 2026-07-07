package com.ecommerce.demo.common.error;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.ecommerce.demo.common.enums.ErrorCode;
import com.ecommerce.demo.common.exception.ApiError;

import jakarta.servlet.http.HttpServletRequest;

@Component
public class ErrorResponseFactory {

    public ApiError build(
            ErrorCode code,
            String message,
            HttpStatus status,
            HttpServletRequest request
    ) {

        return ApiError.builder()
                .code(code.name())
                .message(message)
                .status(status.value())
                .timestamp(LocalDateTime.now())
                .path(request.getRequestURI())
                .requestId(UUID.randomUUID().toString())
                .build();

    }

}

