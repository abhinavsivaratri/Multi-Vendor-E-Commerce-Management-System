package com.ooad.ecommerce.pattern.strategy;

public class CardPayment implements PaymentStrategy {
    @Override
    public boolean processPayment(double amount) {
        System.out.println("Processing Card payment of Rs. " + amount);
        return true;
    }

    @Override
    public String getPaymentTypeName() {
        return "CARD";
    }
}
