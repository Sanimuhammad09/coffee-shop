package com.coffeeshop.factory;

/**
 * Factory Method Pattern: Creates concrete Coffee objects based on type.
 */
public class CoffeeFactory {
    public static Coffee createCoffee(String type) {
        if (type == null) {
            return null;
        }
        switch (type.toLowerCase()) {
            case "espresso":
                return new Espresso();
            case "cappuccino":
                return new Cappuccino();
            default:
                throw new IllegalArgumentException("Unknown coffee type: " + type);
        }
    }
}
