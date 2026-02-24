package com.coffeeshop.strategy;

/**
 * Strategy Pattern: Calculates price for platinum customers.
 */
public class PlatinumStrategy implements PricingStrategy {
    @Override
    public double calculatePrice(double basePrice) {
        return basePrice * 0.80; // 20% discount
    }
}
