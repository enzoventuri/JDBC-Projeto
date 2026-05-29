package com.example.exceptions;

public class InvalidInfoException extends RuntimeException {
    InvalidInfoException(String message) {
        super(message);
    }
}
