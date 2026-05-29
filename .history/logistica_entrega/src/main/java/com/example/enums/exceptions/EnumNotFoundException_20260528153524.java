package com.example.enums.exceptions;

public class EnumNotFoundException extends RuntimeException {
    public EnumNotFoundException(String message) {
        super(message);
    }
}
