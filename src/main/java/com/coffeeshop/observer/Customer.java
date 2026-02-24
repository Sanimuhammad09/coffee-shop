package com.coffeeshop.observer;

/**
 * Observer Pattern: A concrete observer (Customer) receiving notifications.
 */
public class Customer implements OrderObserver {
    private String name;

    public Customer(String name) {
        this.name = name;
    }

    @Override
    public void update(String orderStatus) {
        System.out.println("Customer " + name + " notified: " + orderStatus);
    }

    public String getName() {
        return name;
    }
}
