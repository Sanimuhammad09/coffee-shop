package com.coffeeshop.core;

import com.coffeeshop.adapter.ExternalPaymentService;
import com.coffeeshop.adapter.PaymentAdapter;
import com.coffeeshop.adapter.PaymentProcessor;
import com.coffeeshop.command.OrderInvoker;
import com.coffeeshop.command.PlaceOrderCommand;
import com.coffeeshop.factory.Coffee;
import com.coffeeshop.observer.OrderNotifier;
import com.coffeeshop.observer.OrderObserver;
import com.coffeeshop.strategy.PricingStrategy;
import com.coffeeshop.template.CoffeePreparationTemplate;
import com.coffeeshop.template.StandardCoffeePreparation;

/**
 * Singleton Pattern: Ensures only one instance of the CoffeeShop exists.
 * Facade Pattern: Provides a simplified interface to the complex subsystem of
 * ordering,
 * decorating, and paying for coffee.
 */
public class CoffeeShop {
    private static CoffeeShop instance;

    private OrderNotifier orderNotifier;
    private OrderInvoker orderInvoker;
    private PaymentProcessor paymentProcessor;
    private CoffeePreparationTemplate preparationTemplate;

    private CoffeeShop() {
        // Initialize subsystems
        this.orderNotifier = new OrderNotifier();
        this.orderInvoker = new OrderInvoker();
        // Setup adapter
        this.paymentProcessor = new PaymentAdapter(new ExternalPaymentService());
        this.preparationTemplate = new StandardCoffeePreparation();
    }

    public static synchronized CoffeeShop getInstance() {
        if (instance == null) {
            instance = new CoffeeShop();
        }
        return instance;
    }

    // Facade Methods

    public void addObserver(OrderObserver observer) {
        orderNotifier.addObserver(observer);
    }

    public void placeOrder(Coffee coffee, PricingStrategy pricingStrategy) {
        // 1. Calculate price
        double originalPrice = coffee.getCost();
        double finalPrice = pricingStrategy.calculatePrice(originalPrice);
        System.out.println("\n--- New Order ---");
        System.out.println("Order: " + coffee.getDescription());
        System.out.println("Base Price: $" + String.format("%.2f", originalPrice));
        System.out.println("Final Price (after discount): $" + String.format("%.2f", finalPrice));

        // 2. Wrap order in a Command
        PlaceOrderCommand command = new PlaceOrderCommand(coffee);
        orderInvoker.takeOrder(command);

        // 3. Process Commands
        orderInvoker.placeOrders();

        // 4. Prepare Coffee (Template Method)
        preparationTemplate.prepareCoffee(coffee);

        // 5. Process Payment (Adapter)
        paymentProcessor.processPayment(finalPrice);

        // 6. Notify Observers
        orderNotifier.notifyObservers("Order for " + coffee.getDescription() + " is ready!");
    }
}
