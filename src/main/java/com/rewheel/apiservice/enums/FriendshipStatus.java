package com.rewheel.apiservice.enums;

import lombok.Getter;

@Getter
public enum FriendshipStatus {
    PENDING("pending"),
    ACCEPTED("accepted"),
    REJECTED("rejected");

    private final String displayValue;

    FriendshipStatus(String displayValue) {
        this.displayValue = displayValue;
    }
}
