package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.model.Customer;
import com.ooad.ecommerce.service.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService customerService;
    private final UserService userService;
    private final OrderService orderService;

    public CustomerController(CustomerService customerService, UserService userService, OrderService orderService) {
        this.customerService = customerService;
        this.userService = userService;
        this.orderService = orderService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        userService.findByEmail(authentication.getName())
                .ifPresentOrElse(user -> {
                    model.addAttribute("customer", user);
                    if (user instanceof Customer) {
                        model.addAttribute("orders", orderService.findByCustomer((Customer) user));
                    }
                }, () -> {
                    model.addAttribute("error", "Customer not found");
                });
        return "customer/dashboard";
    }

    @GetMapping("/profile")
    public String profile(Authentication authentication, Model model) {
        userService.findByEmail(authentication.getName())
                .ifPresent(user -> model.addAttribute("customer", user));
        return "customer/profile";
    }
}
