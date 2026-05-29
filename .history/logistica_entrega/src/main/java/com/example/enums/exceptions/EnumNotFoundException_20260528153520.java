package com.example.enums.exceptions;

public class EnumNotFoundException extends RuntimeExceptionException {
    public EnumNotFoundException(String message) {
        super(message);
    }
}
