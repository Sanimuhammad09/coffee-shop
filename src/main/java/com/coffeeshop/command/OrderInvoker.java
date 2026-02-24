package com.coffeeshop.command;

import java.util.ArrayList;
import java.util.List;

/**
 * Command Pattern: The Invoker that executed commands.
 */
public class OrderInvoker {
    private List<Command> commandList = new ArrayList<>();

    public void takeOrder(Command command) {
        commandList.add(command);
    }

    public void placeOrders() {
        for (Command command : commandList) {
            command.execute();
        }
        commandList.clear();
    }
}
