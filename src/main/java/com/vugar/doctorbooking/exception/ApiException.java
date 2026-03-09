package com.vugar.doctorbooking.exception;

public class ApiException extends RuntimeException {

    public ApiException(String message) {
        super(message);
    }
}