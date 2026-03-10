package com.Steam.Domain.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ErrorResponse {
    private String message;
    private Integer statusCode;
    private LocalDateTime timestamp;

    public ErrorResponse(String message, Integer statusCode, LocalDateTime timestamp) {
        this.message = message;
        this.statusCode = statusCode;
        this.timestamp = timestamp;
    }


}
