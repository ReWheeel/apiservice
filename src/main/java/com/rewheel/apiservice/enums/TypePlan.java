package com.rewheel.apiservice.enums;

import lombok.Getter;

@Getter
public enum TypePlan {
    //* Enum for the different types of plans
    //* Basic plan is the free plan
    BASIC("basic"),
    //* Premium plan is the paid plan for one month
    PREMIUM("premium"),
    //* Premium plus plan is the paid plan for one year
    PREMIUM_PLUS("premium_plus");

    private final String value;

    TypePlan(String value) {
        this.value = value;
    }

}
