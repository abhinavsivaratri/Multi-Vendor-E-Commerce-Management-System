package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.model.Cart;
import com.ooad.ecommerce.model.Customer;
import com.ooad.ecommerce.service.CartService;
import com.ooad.ecommerce.service.CustomerService;
import com.ooad.ecommerce.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;
    private final CustomerService customerService;
    private final UserService userService;

    public CartController(CartService cartService, CustomerService customerService, UserService userService) {
        this.cartService = cartService;
        this.customerService = customerService;
        this.userService = userService;
    }

    @GetMapping
    public String viewCart(Authentication authentication, Model model) {
        userService.findByEmail(authentication.getName()).ifPresent(user -> {
            if (user instanceof Customer) {
                Customer customer = (Customer) user;
                cartService.findByCustomer(customer).ifPresent(cart -> {
                    model.addAttribute("cart", cart);
                    model.addAttribute("total", cartService.getCartTotal(cart));
                });
            }
        });
        return "customer/cart";
    }

    @PostMapping("/add")
    public String addToCart(Authentication authentication, @RequestParam Long productId, @RequestParam(defaultValue = "1") int quantity) {
        userService.findByEmail(authentication.getName()).ifPresent(user -> {
            if (user instanceof Customer) {
                Customer customer = (Customer) user;
                cartService.findByCustomer(customer).ifPresent(cart -> {
                    cartService.addItemToCart(cart, productId, quantity);
                });
            }
        });
        return "redirect:/products";
    }

    @PostMapping("/remove/{cartItemId}")
    public String removeFromCart(Authentication authentication, @PathVariable Long cartItemId) {
        userService.findByEmail(authentication.getName()).ifPresent(user -> {
            if (user instanceof Customer) {
                Customer customer = (Customer) user;
                cartService.findByCustomer(customer).ifPresent(cart -> {
                    cartService.removeItemFromCart(cart, cartItemId);
                });
            }
        });
        return "redirect:/cart";
    }
}
