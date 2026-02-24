# Coffee Shop Design Patterns Simulation

This is a Java application simulating a coffee shop. It demonstrates the implementation of 10 structural and behavioral design patterns in an application context.

## Demonstrated Patterns
1. **Singleton**: `CoffeeShop` (Manage global instance).
2. **Factory Method**: Produces concrete `Coffee` instances (`Espresso`, `Cappuccino`).
3. **Observer**: Notifies customers when their coffee is ready.
4. **Strategy**: Implements 3 pricing strategies based on customer loyalty (`Regular`, `Gold`, `Platinum`).
5. **Decorator**: Allows adding extras to coffee (Milk, Sugar).
6. **Command**: Encapsulates coffee order placement.
7. **Adapter**: Integrates a mock external payment system.
8. **Facade**: Simplifies ordering flows.
9. **Prototype**: Clones a base coffee order.
10. **Template Method**: Defines standard coffee preparation steps.

## Requirements
- Java 17
- Maven 3.8+

## How to Build
```sh
mvn clean install
```

## How to Run Tests
```sh
mvn test
```

## How to Run the App
```sh
mvn exec:java -Dexec.mainClass="com.coffeeshop.Main"
```
