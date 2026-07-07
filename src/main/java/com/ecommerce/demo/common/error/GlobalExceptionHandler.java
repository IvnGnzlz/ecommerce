package com.ecommerce.demo.common.error;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.ecommerce.demo.common.enums.ErrorCode;
import com.ecommerce.demo.common.exception.ApiError;
import com.ecommerce.demo.common.exception.BussinessException;
import com.ecommerce.demo.common.exception.IntegrationException;
import com.ecommerce.demo.common.exception.ResourceNotFoundException;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

        private final ErrorResponseFactory errorResponseFactory;

        @ExceptionHandler(Exception.class)
        public ResponseEntity<ApiError> handleRuntime(BussinessException ex, HttpServletRequest request) {

                return ResponseEntity
                                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body(errorResponseFactory.build(
                                                ErrorCode.INTERNAL_ERROR,
                                                ex.getMessage(),
                                                HttpStatus.INTERNAL_SERVER_ERROR,
                                                request));
        }

        @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<ApiError> handleNotFound(ResourceNotFoundException ex, HttpServletRequest request) {

                return ResponseEntity
                                .status(HttpStatus.NOT_FOUND)
                                .body(errorResponseFactory.build(
                                                ex.getCode(),
                                                ex.getMessage(),
                                                HttpStatus.NOT_FOUND,
                                                request));
        }

        @ExceptionHandler(IntegrationException.class)
        public ResponseEntity<ApiError> handleIntegration(IntegrationException ex, HttpServletRequest request) {

                return ResponseEntity
                                .status(HttpStatus.BAD_GATEWAY)
                                .body(errorResponseFactory.build(
                                                ex.getCode(),
                                                ex.getMessage(),
                                                HttpStatus.BAD_GATEWAY,
                                                request));
        }

        @ExceptionHandler(BussinessException.class)
        public ResponseEntity<ApiError> handleBusiness(
                        BussinessException ex,
                        HttpServletRequest request) {

                return ResponseEntity
                                .badRequest()
                                .body(errorResponseFactory.build(
                                                ex.getCode(),
                                                ex.getMessage(),
                                                HttpStatus.BAD_REQUEST,
                                                request));
        }

}
