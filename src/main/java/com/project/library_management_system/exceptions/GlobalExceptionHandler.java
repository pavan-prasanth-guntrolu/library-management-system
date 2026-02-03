package com.project.library_management_system.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    public ResponseEntity<ApiResponse<?>> handleResourceNotFound(ResourceNotFoundException exception){
        ApiError errorResponse=new ApiError(HttpStatus.NOT_FOUND,exception.getMessage());

//        return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
        return buildErrorResponseEntity(errorResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleGlobalException(Exception exception) {

        ApiError errorResponse = new ApiError(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Internal Server Error"
        );

//        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        return buildErrorResponseEntity(errorResponse);
    }

    private ResponseEntity<ApiResponse<?>> buildErrorResponseEntity(ApiError apiError) {
        return new ResponseEntity<>(new ApiResponse<>(apiError),apiError.getStatus());
    }
}
