package com.nathdev.nathandev.common.exceptions.classes;

public class RequestNotValidException extends RuntimeException {
    public RequestNotValidException(String message) {
        super(message);
    }
}
