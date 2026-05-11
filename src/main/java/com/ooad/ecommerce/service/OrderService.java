package com.ooad.ecommerce.service;

import com.ooad.ecommerce.enums.OrderStatus;
import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.pattern.observer.OrderEventPublisher;
import com.ooad.ecommerce.repository.*;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DESIGN PRINCIPLE: SRP — OrderService only handles order lifecycle.
 * Payment and Shipment handling are delegated to their respective services.
 */
@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartItemRepository cartItemRepository;
    private final OrderEventPublisher orderEventPublisher;

    public OrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository,
                        CartItemRepository cartItemRepository, OrderEventPublisher orderEventPublisher) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.cartItemRepository = cartItemRepository;
        this.orderEventPublisher = orderEventPublisher;
    }

    public Order createOrder(Customer customer, Seller seller, Cart cart, String shippingAddress) {
        Order order = new Order();
        order.setCustomer(customer);
        order.setSeller(seller);
        order.setShippingAddress(shippingAddress);
        order.setStatus(OrderStatus.PENDING);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(cart.getTotal());

        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem cartItem : cart.getItems()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPriceAtOrder(cartItem.getProduct().getPrice());
            orderItem.setOrder(order);
            orderItems.add(orderItem);
        }
        order.setOrderItems(orderItems);

        Order savedOrder = orderRepository.save(order);
        for (OrderItem item : orderItems) {
            orderItemRepository.save(item);
        }

        // Clear cart
        cart.getItems().clear();

        return savedOrder;
    }

    public Optional<Order> findById(Long orderId) {
        return orderRepository.findById(orderId);
    }

    public List<Order> findByCustomer(Customer customer) {
        return orderRepository.findByCustomer(customer);
    }

    public List<Order> findBySeller(Seller seller) {
        return orderRepository.findBySeller(seller);
    }

    public void updateOrderStatus(Long orderId, OrderStatus status) {
        Optional<Order> order = orderRepository.findById(orderId);
        if (order.isPresent()) {
            order.get().setStatus(status);
            orderRepository.save(order.get());
            orderEventPublisher.notifyOrderStatusChanged(order.get());
        }
    }

    public void cancelOrder(Long orderId) {
        updateOrderStatus(orderId, OrderStatus.CANCELLED);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
