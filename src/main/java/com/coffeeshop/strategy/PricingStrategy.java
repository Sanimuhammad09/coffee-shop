package com.coffeeshop.strategy;

/**
 * Strategy Pattern: Defines the interface for different pricing algorithms.
 */
public interface PricingStrategy {
    double calculatePrice(double basePrice);
}
