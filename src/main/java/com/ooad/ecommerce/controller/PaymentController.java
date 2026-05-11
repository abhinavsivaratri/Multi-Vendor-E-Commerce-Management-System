package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.enums.PaymentType;
import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.service.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/payment")
public class PaymentController {

    private final PaymentService paymentService;
    private final OrderService orderService;
    private final UserService userService;
    private final CouponService couponService;

    public PaymentController(PaymentService paymentService, OrderService orderService,
                            UserService userService, CouponService couponService) {
        this.paymentService = paymentService;
        this.orderService = orderService;
        this.userService = userService;
        this.couponService = couponService;
    }

    @GetMapping("/checkout/{orderId}")
    public String checkout(@PathVariable Long orderId, Model model, Authentication authentication) {
        Order order = orderService.findById(orderId).orElse(null);
        if (order == null) {
            return "redirect:/cart";
        }
        model.addAttribute("order", order);
        model.addAttribute("paymentTypes", PaymentType.values());
        return "payment/checkout";
    }

    @PostMapping("/process")
    public String processPayment(Authentication authentication, @RequestParam Long orderId,
                                 @RequestParam PaymentType paymentType,
                                 @RequestParam(required = false) String couponCode) {
        Order order = orderService.findById(orderId).orElse(null);
        if (order != null) {
            double amount = order.getTotalAmount();
            
            // Apply coupon if provided
            if (couponCode != null && !couponCode.isEmpty()) {
                Coupon coupon = couponService.getCouponByCode(couponCode);
                if (coupon != null) {
                    double discount = couponService.calculateDiscount(amount, coupon);
                    amount -= discount;
                }
            }

            Payment payment = paymentService.processPayment(order, paymentType);
            order.setPayment(payment);
            orderService.updateOrderStatus(orderId, com.ooad.ecommerce.enums.OrderStatus.CONFIRMED);

            return "redirect:/payment/success?orderId=" + orderId;
        }
        return "redirect:/orders";
    }

    @GetMapping("/success")
    public String paymentSuccess(@RequestParam Long orderId, Model model) {
        Order order = orderService.findById(orderId).orElse(null);
        model.addAttribute("order", order);
        return "payment/success";
    }
}
