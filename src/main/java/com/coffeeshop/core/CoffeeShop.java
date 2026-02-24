package com.coffeeshop.core;

/**
 * Singleton Pattern: Ensures only one instance of the CoffeeShop exists.
 * Facade Pattern: Will provide a simplified interface to the complex subsystem of ordering,
 * decorating, and paying for coffee.
 */
public class CoffeeShop {
    private static CoffeeShop instance;

    private CoffeeShop() {
        // Private constructor to prevent instantiation
    }

    public static synchronized CoffeeShop getInstance() {
        if (instance == null) {
            instance = new CoffeeShop();
        }
        return instance;
    }
}
