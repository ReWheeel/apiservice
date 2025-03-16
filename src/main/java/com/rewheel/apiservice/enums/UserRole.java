package com.rewheel.apiservice.enums;

import lombok.Getter;

@Getter
public enum UserRole {
    ADMIN("admin"),
    MODERATOR("mod"),
    USER("user");

    private final String displayValue;

    UserRole(String displayValue) {
        this.displayValue = displayValue;
    }
}
