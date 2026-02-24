package com.coffeeshop.observer;

/**
 * Observer Pattern: The interface for observers who want to be notified of
 * order status changes.
 */
public interface OrderObserver {
    void update(String orderStatus);
}
