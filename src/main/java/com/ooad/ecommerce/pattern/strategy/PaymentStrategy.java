package com.ooad.ecommerce.pattern.strategy;

/**
 * DESIGN PATTERN: Strategy (Behavioral)
 * Defines a family of payment algorithms, encapsulates each one, and makes them interchangeable.
 */
public interface PaymentStrategy {
    boolean processPayment(double amount);
    String getPaymentTypeName();
}
