package com.coffeeshop.strategy;

/**
 * Strategy Pattern: Calculates price for regular customers (no discount).
 */
public class RegularStrategy implements PricingStrategy {
    @Override
    public double calculatePrice(double basePrice) {
        return basePrice; // 0% discount
    }
}
