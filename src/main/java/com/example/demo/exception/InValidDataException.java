package com.example.demo.exception;

import org.springframework.http.HttpStatus;

public class InValidDataException extends ApplicationException{
    private String message;
    public InValidDataException(String message) {
        super(HttpStatus.BAD_REQUEST, message);
    }
}
