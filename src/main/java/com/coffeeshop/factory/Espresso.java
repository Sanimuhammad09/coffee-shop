package com.coffeeshop.factory;

public class Espresso implements Coffee {
    @Override
    public String getDescription() {
        return "Espresso";
    }

    @Override
    public double getCost() {
        return 3.00;
    }

    @Override
    public Coffee clone() {
        try {
            return (Coffee) super.clone();
        } catch (CloneNotSupportedException e) {
            return new Espresso();
        }
    }
}
