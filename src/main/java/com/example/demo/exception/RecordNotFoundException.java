package com.example.demo.exception;

import org.springframework.http.HttpStatus;

public class RecordNotFoundException extends ApplicationException{

    public RecordNotFoundException(String message) {
        super(HttpStatus.NOT_FOUND, message);
    }
}
