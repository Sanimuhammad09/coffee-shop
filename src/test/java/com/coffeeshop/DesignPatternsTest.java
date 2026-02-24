package com.coffeeshop;

import com.coffeeshop.core.CoffeeShop;
import com.coffeeshop.decorator.MilkDecorator;
import com.coffeeshop.decorator.SugarDecorator;
import com.coffeeshop.factory.Coffee;
import com.coffeeshop.factory.CoffeeFactory;
import com.coffeeshop.observer.Customer;
import com.coffeeshop.strategy.GoldStrategy;
import com.coffeeshop.strategy.PricingStrategy;
import com.coffeeshop.strategy.RegularStrategy;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DesignPatternsTest {

    @Test
    public void testSingletonInstance() {
        CoffeeShop instance1 = CoffeeShop.getInstance();
        CoffeeShop instance2 = CoffeeShop.getInstance();
        assertEquals(instance1, instance2,
                "Both instances of CoffeeShop should be exactly the same (Singleton pattern).");
    }

    @Test
    public void testFactoryMethod() {
        Coffee espresso = CoffeeFactory.createCoffee("espresso");
        assertEquals("Espresso", espresso.getDescription());
        assertEquals(3.00, espresso.getCost());

        Coffee cappuccino = CoffeeFactory.createCoffee("cappuccino");
        assertEquals("Cappuccino", cappuccino.getDescription());
        assertEquals(4.50, cappuccino.getCost());
    }

    @Test
    public void testDecoratorPattern() {
        Coffee coffee = CoffeeFactory.createCoffee("espresso");
        coffee = new MilkDecorator(coffee);
        coffee = new SugarDecorator(coffee);

        assertEquals("Espresso, Milk, Sugar", coffee.getDescription());
        assertEquals(3.70, coffee.getCost(), 0.001);
    }

    @Test
    public void testStrategyPattern() {
        PricingStrategy regular = new RegularStrategy();
        assertEquals(10.0, regular.calculatePrice(10.0), 0.001);

        PricingStrategy gold = new GoldStrategy();
        assertEquals(9.0, gold.calculatePrice(10.0), 0.001); // 10% off
    }

    @Test
    public void testPrototypePattern() {
        Coffee original = CoffeeFactory.createCoffee("espresso");
        Coffee clone = original.clone();

        assertNotSame(original, clone, "Cloned instance should be a different object");
        assertEquals(original.getDescription(), clone.getDescription());
        assertEquals(original.getCost(), clone.getCost(), 0.001);
    }

    @Test
    public void testFacadeCommandTemplateAdapterObserver() {
        // Redirect System.out to capture output
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        CoffeeShop shop = CoffeeShop.getInstance();

        Customer alice = new Customer("Alice");
        shop.addObserver(alice);

        Coffee coffee = CoffeeFactory.createCoffee("cappuccino");
        coffee = new MilkDecorator(coffee); // 4.50 + 0.50 = 5.00
        PricingStrategy pricing = new GoldStrategy(); // 10% off -> 4.50

        // This method invocation tests the Facade, which intern tests:
        // Command (OrderInvoker), Template (CoffeePreparationTemplate),
        // Adapter (PaymentProcessor), and Observer (OrderNotifier)
        shop.placeOrder(coffee, pricing);

        String output = outContent.toString();

        System.setOut(originalOut);

        // Verification of sub-system executions through standard output behavior:

        // Strategy Verification
        assertTrue(output.contains("Final Price (after discount): $4.50"), "Strategy pattern calculation failed.");

        // Command Verification
        assertTrue(output.contains("Processing order: Cappuccino, Milk - $5.0"), "Command pattern execution missing.");

        // Template Method Verification
        assertTrue(output.contains("Boiling water"), "Template Method boil missing.");
        assertTrue(output.contains("Brewing espresso shot"), "Template Method brew missing.");

        // Adapter Verification
        assertTrue(output.contains("External Payment Service processed payment of $4.50"),
                "Adapter pattern payment missing.");

        // Observer Verification
        assertTrue(output.contains("Customer Alice notified: Order for Cappuccino, Milk is ready!"),
                "Observer pattern notification missing.");
    }
}
