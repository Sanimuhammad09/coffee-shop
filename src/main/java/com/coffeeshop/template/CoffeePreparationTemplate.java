package com.coffeeshop.template;

import com.coffeeshop.factory.Coffee;

/**
 * Template Method Pattern: Defines the skeleton for preparing a coffee.
 */
public abstract class CoffeePreparationTemplate {

    // The template method establishing the algorithm sequence
    public final void prepareCoffee(Coffee coffee) {
        boilWater();
        brewEspresso();
        pourInCup();
        addExtras(coffee);
        System.out.println("Coffee is ready: " + coffee.getDescription());
    }

    private void boilWater() {
        System.out.println("Boiling water");
    }

    private void brewEspresso() {
        System.out.println("Brewing espresso shot");
    }

    private void pourInCup() {
        System.out.println("Pouring into cup");
    }

    // Abstract method to be implemented by subclasses
    protected abstract void addExtras(Coffee coffee);
}
