package com.coffeeshop.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Observer Pattern: The Subject that maintains a list of observers and notifies
 * them of state changes.
 */
public class OrderNotifier {
    private List<OrderObserver> observers = new ArrayList<>();

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String status) {
        for (OrderObserver observer : observers) {
            observer.update(status);
        }
    }
}
