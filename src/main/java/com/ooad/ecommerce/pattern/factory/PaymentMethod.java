package com.ooad.ecommerce.pattern.factory;

import com.ooad.ecommerce.pattern.strategy.PaymentStrategy;

public interface PaymentMethod {
    PaymentStrategy createPayment();
}
