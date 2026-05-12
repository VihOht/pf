package com.example.pf.exceptions;

public class ForbiddenException extends RuntimeException{
    public ForbiddenException(String description) {
        super(description);
    }
}
