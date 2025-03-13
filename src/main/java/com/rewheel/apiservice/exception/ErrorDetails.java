package com.rewheel.apiservice.exception;

import java.time.LocalDateTime;

public record ErrorDetails(String message, LocalDateTime timestamp) {

}
