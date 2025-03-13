package com.rewheel.apiservice.exception;

public class ErrorDetails extends RuntimeException {
  public ErrorDetails(String message) {
    super(message);
  }
}
