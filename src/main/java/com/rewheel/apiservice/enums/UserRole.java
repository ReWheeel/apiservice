package com.rewheel.apiservice.enums;

public enum UserRole {
    ADMIN("admin"),
    MODERATOR("mod"),
    USER("user");

    private final String displayValue;

    UserRole(String displayValue) {
        this.displayValue = displayValue;
    }
}
