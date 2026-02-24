package com.coffeeshop.adapter;

/**
 * Adapter Pattern: Connects the ExternalPaymentService to our PaymentProcessor
 * interface.
 */
public class PaymentAdapter implements PaymentProcessor {
    private ExternalPaymentService externalPaymentService;

    public PaymentAdapter(ExternalPaymentService externalPaymentService) {
        this.externalPaymentService = externalPaymentService;
    }

    @Override
    public void processPayment(double amount) {
        // Adapt the call from our interface to the external one
        externalPaymentService.makePayment(amount);
    }
}
