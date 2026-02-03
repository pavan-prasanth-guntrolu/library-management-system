package com.project.library_management_system.exceptions;

import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
public class ApiError {
    private LocalDateTime timestamp;
    private HttpStatus status;
    private String message;

    public ApiError(HttpStatus status, String message){
        this.timestamp=LocalDateTime.now();
        this.status=status;
        this.message=message;
    }
}