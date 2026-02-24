package com.coffeeshop.command;

import com.coffeeshop.factory.Coffee;

/**
 * Command Pattern: A concrete command to place an order.
 */
public class PlaceOrderCommand implements Command {
    private Coffee coffee;

    public PlaceOrderCommand(Coffee coffee) {
        this.coffee = coffee;
    }

    @Override
    public void execute() {
        System.out.println("Processing order: " + coffee.getDescription() + " - $" + coffee.getCost());
    }
}
