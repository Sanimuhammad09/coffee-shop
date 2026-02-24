package com.coffeeshop.decorator;

import com.coffeeshop.factory.Coffee;

/**
 * Decorator Pattern: Adds milk to a coffee.
 */
public class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Milk";
    }

    @Override
    public double getCost() {
        return super.getCost() + 0.50;
    }
}
