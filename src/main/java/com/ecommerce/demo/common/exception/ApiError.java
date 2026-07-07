package com.ecommerce.demo.common.exception;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ApiError {

    private String code;
    private String message;
    private int status;
    private LocalDateTime timestamp;
    private String path;
    private String requestId;
}
