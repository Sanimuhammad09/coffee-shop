package com.coffeeshop.decorator;

import com.coffeeshop.factory.Coffee;

/**
 * Decorator Pattern: The base class for extras that can be added to a Coffee.
 */
public abstract class CoffeeDecorator implements Coffee {
    protected Coffee decoratedCoffee;

    public CoffeeDecorator(Coffee coffee) {
        this.decoratedCoffee = coffee;
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription();
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost();
    }

    @Override
    public Coffee clone() {
        try {
            CoffeeDecorator cloned = (CoffeeDecorator) super.clone();
            cloned.decoratedCoffee = this.decoratedCoffee.clone();
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
