package com.rewheel.apiservice.exception;

public class InvalidEnum extends RuntimeException {
    public InvalidEnum(String message) {
        super(message);
    }
}
