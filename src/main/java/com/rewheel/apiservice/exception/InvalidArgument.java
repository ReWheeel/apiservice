package com.rewheel.apiservice.exception;

public class InvalidArgument extends RuntimeException {
    public InvalidArgument(String message) {
        super(message);
    }
}
