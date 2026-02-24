package com.coffeeshop.factory;

/**
 * Factory Method Pattern: The base interface for different types of coffee.
 * Prototype Pattern: Implements Cloneable so we can clone an order.
 */
public interface Coffee extends Cloneable {
    String getDescription();
    double getCost();
    Coffee clone();
}
