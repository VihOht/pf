package com.example.pf.exceptions;

import lombok.AllArgsConstructor;

public class NotFoundException extends RuntimeException{
    public NotFoundException(String description) {
        super(description);
    }
}
