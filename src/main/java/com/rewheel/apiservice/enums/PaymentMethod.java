package com.rewheel.apiservice.enums;

import lombok.Getter;

@Getter
public enum PaymentMethod {
    PAYPAL("paypal"),
    STRIPE("stripe"),
    MERCADOPAGO("mercadopago");

   private final String displayValue;

    PaymentMethod(String displayValue) {
        this.displayValue = displayValue;
    }
}
