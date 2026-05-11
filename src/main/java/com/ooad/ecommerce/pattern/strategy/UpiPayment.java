package com.ooad.ecommerce.pattern.strategy;

public class UpiPayment implements PaymentStrategy {
    @Override
    public boolean processPayment(double amount) {
        System.out.println("Processing UPI payment of Rs. " + amount);
        return true;
    }

    @Override
    public String getPaymentTypeName() {
        return "UPI";
    }
}
