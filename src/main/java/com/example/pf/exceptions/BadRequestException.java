package com.example.pf.exceptions;

public class BadRequestException extends RuntimeException{
    public BadRequestException(String description) {
        super(description);
    }
}
