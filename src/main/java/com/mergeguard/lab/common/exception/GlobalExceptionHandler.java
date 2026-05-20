package com.mergeguard.lab.common.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.mergeguard.lab.common.response.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ApiResponse<?> handle(RuntimeException e) {
        return ApiResponse.fail("[ERROR]" + e.getMessage());
    }
}