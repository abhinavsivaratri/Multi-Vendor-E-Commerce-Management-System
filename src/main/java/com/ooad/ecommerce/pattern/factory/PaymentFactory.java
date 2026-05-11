package com.ooad.ecommerce.pattern.factory;

import com.ooad.ecommerce.enums.PaymentType;
import com.ooad.ecommerce.pattern.strategy.*;

/**
 * DESIGN PATTERN: Factory Method (Creational)
 * Creates payment strategy objects based on payment type.
 */
public class PaymentFactory {

    public static PaymentStrategy createPaymentStrategy(PaymentType paymentType) {
        return switch (paymentType) {
            case UPI -> new UpiPayment();
            case CARD -> new CardPayment();
            case COD -> new CodPayment();
        };
    }
}
