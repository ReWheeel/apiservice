package com.rewheel.apiservice.enums;

import lombok.Getter;

@Getter
public enum TypePlan {
    //* Enum for the different types of plans
    //* Basic plan is the free plan
    BASIC("basic", "Basic plan is the free plan"),
    //* Premium plan is the paid plan for one month
    PREMIUM("premium", "Premium plan is the paid plan for one month"),
    //* Premium plus plan is the paid plan for one year
    PREMIUM_PLUS("premium_plus", "Premium plus plan is the paid plan for one year");

    private final String value;
    private  final String description;
    TypePlan(String value, String description)
    {
        this.description = description;
        this.value = value;

    }

}
