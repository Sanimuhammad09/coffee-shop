package com.coffeeshop.adapter;

/**
 * Adapter Pattern: The Target interface that our system expects.
 */
public interface PaymentProcessor {
    void processPayment(double amount);
}
