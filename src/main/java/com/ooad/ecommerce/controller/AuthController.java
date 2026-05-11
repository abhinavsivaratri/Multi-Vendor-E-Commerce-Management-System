package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.model.Customer;
import com.ooad.ecommerce.model.Seller;
import com.ooad.ecommerce.service.CustomerService;
import com.ooad.ecommerce.service.SellerService;
import com.ooad.ecommerce.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final CustomerService customerService;
    private final SellerService sellerService;
    private final UserService userService;

    public AuthController(CustomerService customerService, SellerService sellerService, UserService userService) {
        this.customerService = customerService;
        this.sellerService = sellerService;
        this.userService = userService;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "auth/login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String name, @RequestParam String email, @RequestParam String password,
                            @RequestParam String userType, @RequestParam(required = false) String storeName,
                            @RequestParam(required = false) String phone) {
        String normalizedEmail = normalizeEmail(email);

        if (userService.findByEmail(normalizedEmail).isPresent()) {
            return "redirect:/register?error=Email already exists";
        }

        if ("customer".equalsIgnoreCase(userType)) {
            Customer customer = new Customer();
            customer.setName(name);
            customer.setEmail(normalizedEmail);
            customer.setPassword(password);
            customerService.registerCustomer(customer);
        } else if ("seller".equalsIgnoreCase(userType)) {
            Seller seller = new Seller();
            seller.setName(name);
            seller.setEmail(normalizedEmail);
            seller.setPassword(password);
            seller.setStoreName(storeName);
            seller.setPhone(phone);
            sellerService.registerSeller(seller);
        }

        return "redirect:/login?success=Registration successful";
    }

    private String normalizeEmail(String email) {
        return email == null ? null : email.trim().toLowerCase();
    }
}
