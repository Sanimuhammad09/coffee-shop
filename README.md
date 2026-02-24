# Coffee Shop Design Patterns Application

This project is a Java-based Coffee Shop simulation designed to demonstrate the effective integration of 10 classic Software Design Patterns within a single application context.

## Application Overview
The application simulates a coffee shop where customers can select different types of coffee, add customized extras, apply loyalty pricing, pay, and receive notifications when their order is ready. The core functionality is orchestrated by a unified Facade system.

---

## ☕ The 10 Design Patterns Implemented

1. **Singleton (`CoffeeShop.java`)**
   Ensures there is exactly one unified instance of the coffee shop managing the entire application's flow.

2. **Factory Method (`CoffeeFactory.java`)**
   Encapsulates the creation logic of different coffee types (e.g., Espresso, Cappuccino) without specifying the exact class to instantiate beforehand.

3. **Observer (`OrderNotifier.java`, `Customer.java`)**
   A pub/sub notification system. Customers (`OrderObserver`) are attached to an `OrderNotifier` and receive text updates on their coffee readiness.

4. **Strategy (`PricingStrategy.java`)**
   Allows dynamically switching algorithms for pricing based on customer loyalty: `RegularStrategy` (0% off), `GoldStrategy` (10% off), and `PlatinumStrategy` (20% off).

5. **Decorator (`CoffeeDecorator.java`)**
   Attaches dynamic add-ons correctly adjusting descriptions and calculating total prices (e.g., `MilkDecorator`, `SugarDecorator`) without altering the base coffee classes.

6. **Command (`PlaceOrderCommand.java`, `OrderInvoker.java`)**
   Encapsulates an order request as an object, parameterizing clients with queue-able transaction queues, delays, or logging operations.

7. **Adapter (`PaymentAdapter.java`)**
   Serves as a bridge between two incompatible interfaces. Wraps the 3rd-party `ExternalPaymentService` inside a local `PaymentProcessor` expected by the shop’s framework.

8. **Facade (`CoffeeShop.java`)**
   Provides a simple, elegant single-point-of-entry `placeOrder()` method hiding the complex interactions between the commands, templates, adapters, factories, and observers.

9. **Prototype (`Coffee.java clone()`)**
   Allows the cloning (deep/shallow copy) of fully customized, potentially heavily decorated coffee orders recursively rather than instantiating them from scratch.

10. **Template Method (`CoffeePreparationTemplate.java`)**
    Defines the skeleton of a coffee preparation algorithm in a parent class, deferring some exact implementation steps (e.g., `addExtras()`) to the `StandardCoffeePreparation` subclass.

---

## Technical Stack
- **Java**: 17
- **Build Tool**: Maven 3.x
- **Testing**: JUnit 5 (Jupiter API)

## Building and Running Tests

To compile the source code and run the comprehensive JUnit 5 test suite covering all pattern implementations:

```bash
mvn clean test
```
