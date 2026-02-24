package com.coffeeshop.template;

import com.coffeeshop.factory.Coffee;

/**
 * Template Method Pattern: Concrete implementation of the preparation step.
 */
public class StandardCoffeePreparation extends CoffeePreparationTemplate {

    @Override
    protected void addExtras(Coffee coffee) {
        System.out.println("Adding requested extras for: " + coffee.getDescription());
        // In a more complex scenario, we would parse the decorators here
        // and add physical ingredients to the cup.
    }
}
