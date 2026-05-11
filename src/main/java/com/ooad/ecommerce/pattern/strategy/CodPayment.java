package com.ooad.ecommerce.pattern.strategy;

public class CodPayment implements PaymentStrategy {
    @Override
    public boolean processPayment(double amount) {
        System.out.println("Processing COD payment of Rs. " + amount);
        return true;
    }

    @Override
    public String getPaymentTypeName() {
        return "COD";
    }
}
