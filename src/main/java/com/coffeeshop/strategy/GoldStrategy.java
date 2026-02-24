package com.coffeeshop.strategy;

/**
 * Strategy Pattern: Calculates price for gold customers.
 */
public class GoldStrategy implements PricingStrategy {
    @Override
    public double calculatePrice(double basePrice) {
        return basePrice * 0.90; // 10% discount
    }
}
