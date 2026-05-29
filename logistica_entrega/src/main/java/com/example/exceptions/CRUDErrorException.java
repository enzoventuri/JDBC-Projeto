package com.example.exceptions;

public class CRUDErrorException extends RuntimeException {
    public CRUDErrorException(String message) {
        super(message);
    }
}
