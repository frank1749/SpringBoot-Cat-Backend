package com.example.springbootbackend.exception;

public class TheCatApiException extends RuntimeException {
    public TheCatApiException(String message) {
        super(message);
    }

    public TheCatApiException(String message, Throwable cause) {
        super(message, cause);
    }
}

