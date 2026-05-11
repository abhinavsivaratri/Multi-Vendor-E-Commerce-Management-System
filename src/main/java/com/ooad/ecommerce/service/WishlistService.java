package com.ooad.ecommerce.service;

import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.repository.*;
import org.springframework.stereotype.Service;

@Service
public class WishlistService {

    private final WishlistRepository wishlistRepository;
    private final ProductRepository productRepository;

    public WishlistService(WishlistRepository wishlistRepository, ProductRepository productRepository) {
        this.wishlistRepository = wishlistRepository;
        this.productRepository = productRepository;
    }

    public Wishlist getWishlistByCustomer(Customer customer) {
        return wishlistRepository.findByCustomer(customer).orElse(null);
    }

    public Wishlist addProductToWishlist(Customer customer, Long productId) {
        Wishlist wishlist = wishlistRepository.findByCustomer(customer).orElse(null);
        if (wishlist != null) {
            Product product = productRepository.findById(productId).orElse(null);
            if (product != null) {
                wishlist.addProduct(product);
                wishlistRepository.save(wishlist);
            }
        }
        return wishlist;
    }

    public Wishlist removeProductFromWishlist(Customer customer, Long productId) {
        Wishlist wishlist = wishlistRepository.findByCustomer(customer).orElse(null);
        if (wishlist != null) {
            Product product = productRepository.findById(productId).orElse(null);
            if (product != null) {
                wishlist.removeProduct(product);
                wishlistRepository.save(wishlist);
            }
        }
        return wishlist;
    }
}
