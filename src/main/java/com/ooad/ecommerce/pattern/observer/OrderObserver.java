package com.ooad.ecommerce.pattern.observer;

import com.ooad.ecommerce.model.Order;

/**
 * DESIGN PATTERN: Observer (Behavioral)
 * Defines an interface for objects that should be notified when an order status changes.
 */
public interface OrderObserver {
    void onOrderStatusChanged(Order order);
}
