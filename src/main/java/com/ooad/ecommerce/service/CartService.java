package com.ooad.ecommerce.service;

import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.repository.*;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    public CartService(CartRepository cartRepository, CartItemRepository cartItemRepository, ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
    }

    public Optional<Cart> findByCustomer(Customer customer) {
        return cartRepository.findByCustomer(customer);
    }

    public Cart addItemToCart(Cart cart, Long productId, int quantity) {
        Optional<Product> product = productRepository.findById(productId);
        if (product.isPresent()) {
            Optional<CartItem> existingItem = cartItemRepository.findByCartAndProduct(cart, product.get());
            if (existingItem.isPresent()) {
                existingItem.get().setQuantity(existingItem.get().getQuantity() + quantity);
                cartItemRepository.save(existingItem.get());
            } else {
                CartItem cartItem = new CartItem();
                cartItem.setProduct(product.get());
                cartItem.setQuantity(quantity);
                cartItem.setCart(cart);
                cart.addItem(cartItem);
            }
        }
        return cartRepository.save(cart);
    }

    public Cart removeItemFromCart(Cart cart, Long cartItemId) {
        Optional<CartItem> cartItem = cartItemRepository.findById(cartItemId);
        if (cartItem.isPresent()) {
            cart.removeItem(cartItem.get());
            cartItemRepository.deleteById(cartItemId);
        }
        return cartRepository.save(cart);
    }

    public void clearCart(Cart cart) {
        cart.getItems().clear();
        cartRepository.save(cart);
    }

    public double getCartTotal(Cart cart) {
        return cart.getTotal();
    }
}
