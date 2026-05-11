package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.model.Customer;
import com.ooad.ecommerce.model.Order;
import com.ooad.ecommerce.service.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
    private final CustomerService customerService;
    private final UserService userService;
    private final CartService cartService;

    public OrderController(OrderService orderService, CustomerService customerService,
                          UserService userService, CartService cartService) {
        this.orderService = orderService;
        this.customerService = customerService;
        this.userService = userService;
        this.cartService = cartService;
    }

    @GetMapping
    public String myOrders(Authentication authentication, Model model) {
        userService.findByEmail(authentication.getName()).ifPresent(user -> {
            if (user instanceof Customer) {
                model.addAttribute("orders", orderService.findByCustomer((Customer) user));
            }
        });
        return "customer/orders";
    }

    @GetMapping("/{id}")
    public String orderDetail(@PathVariable Long id, Model model) {
        Order order = orderService.findById(id).orElse(null);
        model.addAttribute("order", order);
        return "customer/order-detail";
    }

    @PostMapping("/place")
    public String placeOrder(Authentication authentication, @RequestParam String shippingAddress) {
        final Long[] orderIdHolder = new Long[1];

        userService.findByEmail(authentication.getName()).ifPresent(user -> {
            if (user instanceof Customer) {
                Customer customer = (Customer) user;
                cartService.findByCustomer(customer).ifPresent(cart -> {
                    if (!cart.getItems().isEmpty()) {
                        Order order = orderService.createOrder(customer, null, cart, shippingAddress);
                        orderIdHolder[0] = order.getOrderId();
                        cartService.clearCart(cart);
                    }
                });
            }
        });

        if (orderIdHolder[0] != null) {
            return "redirect:/payment/checkout/" + orderIdHolder[0];
        }
        return "redirect:/cart";
    }

    @PostMapping("/cancel/{id}")
    public String cancelOrder(@PathVariable Long id) {
        orderService.cancelOrder(id);
        return "redirect:/orders";
    }
}
