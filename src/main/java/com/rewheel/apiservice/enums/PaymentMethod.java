package com.rewheel.apiservice.enums;

import lombok.Getter;

@Getter
public enum PaymentMethod {
    PAYPAL("paypal"),
    STRIPE("stripe"),
    MERCADOPAGO("mercadopago"),
    NOPAYMENT("nopayment");


   private final String displayValue;

    PaymentMethod(String displayValue) {
        this.displayValue = displayValue;
    }
}
