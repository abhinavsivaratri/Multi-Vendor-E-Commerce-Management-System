package com.ooad.ecommerce.service;

import com.ooad.ecommerce.model.Cart;
import com.ooad.ecommerce.model.Customer;
import com.ooad.ecommerce.model.Wishlist;
import com.ooad.ecommerce.repository.CartRepository;
import com.ooad.ecommerce.repository.CustomerRepository;
import com.ooad.ecommerce.repository.WishlistRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CartRepository cartRepository;
    private final WishlistRepository wishlistRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomerService(CustomerRepository customerRepository, CartRepository cartRepository, 
                            WishlistRepository wishlistRepository, PasswordEncoder passwordEncoder) {
        this.customerRepository = customerRepository;
        this.cartRepository = cartRepository;
        this.wishlistRepository = wishlistRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Customer registerCustomer(Customer customer) {
        customer.setEmail(normalizeEmail(customer.getEmail()));
        customer.setPassword(passwordEncoder.encode(customer.getPassword()));
        customer.setRole("CUSTOMER");
        Customer savedCustomer = customerRepository.save(customer);

        // Create cart for the customer
        Cart cart = new Cart();
        cart.setCustomer(savedCustomer);
        cartRepository.save(cart);

        // Create wishlist for the customer
        Wishlist wishlist = new Wishlist();
        wishlist.setCustomer(savedCustomer);
        wishlistRepository.save(wishlist);

        return savedCustomer;
    }

    public Optional<Customer> findByEmail(String email) {
        return customerRepository.findByEmail(normalizeEmail(email));
    }

    public Optional<Customer> findById(Long id) {
        return customerRepository.findById(id);
    }

    public Customer updateCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    private String normalizeEmail(String email) {
        return email == null ? null : email.trim().toLowerCase();
    }
}
