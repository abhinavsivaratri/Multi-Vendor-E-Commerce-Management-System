package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.model.Customer;
import com.ooad.ecommerce.service.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/wishlist")
public class WishlistController {

    private final WishlistService wishlistService;
    private final UserService userService;

    public WishlistController(WishlistService wishlistService, UserService userService) {
        this.wishlistService = wishlistService;
        this.userService = userService;
    }

    @GetMapping
    public String viewWishlist(Authentication authentication, Model model) {
        userService.findByEmail(authentication.getName()).ifPresent(user -> {
            if (user instanceof Customer) {
                model.addAttribute("wishlist", wishlistService.getWishlistByCustomer((Customer) user));
            }
        });
        return "customer/wishlist";
    }

    @PostMapping("/add/{productId}")
    public String addToWishlist(Authentication authentication, @PathVariable Long productId) {
        userService.findByEmail(authentication.getName()).ifPresent(user -> {
            if (user instanceof Customer) {
                wishlistService.addProductToWishlist((Customer) user, productId);
            }
        });
        return "redirect:/wishlist";
    }

    @PostMapping("/remove/{productId}")
    public String removeFromWishlist(Authentication authentication, @PathVariable Long productId) {
        userService.findByEmail(authentication.getName()).ifPresent(user -> {
            if (user instanceof Customer) {
                wishlistService.removeProductFromWishlist((Customer) user, productId);
            }
        });
        return "redirect:/wishlist";
    }
}
