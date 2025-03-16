package com.rewheel.apiservice.enums;

import lombok.Getter;

@Getter
public enum PaymentMethods {
    PAYPAL("paypal"),
    STRIPE("stripe"),
    MERCALOPAGO("mercalopago");

    private final String displayValue;
    PaymentMethods(String displayValue) {
        this.displayValue = displayValue;
    }
}
