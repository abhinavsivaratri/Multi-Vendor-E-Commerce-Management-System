package com.ooad.ecommerce.pattern.observer;

import com.ooad.ecommerce.model.Notification;
import com.ooad.ecommerce.model.Order;
import com.ooad.ecommerce.repository.NotificationRepository;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationObserver implements OrderObserver {

    private final NotificationRepository notificationRepository;

    public EmailNotificationObserver(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public void onOrderStatusChanged(Order order) {
        Notification notification = new Notification();
        notification.setRecipient(order.getCustomer().getEmail());
        notification.setMessage("Your order #" + order.getOrderId() + " status changed to: " + order.getStatus());
        notificationRepository.save(notification);
        System.out.println("Email notification sent to: " + order.getCustomer().getEmail());
    }
}
