package com.coffeeshop.adapter;

/**
 * Adapter Pattern: The Adaptee (an external payment service with a different
 * interface).
 */
public class ExternalPaymentService {
    public void makePayment(double dollars) {
        System.out.println("External Payment Service processed payment of $" + String.format("%.2f", dollars));
    }
}
