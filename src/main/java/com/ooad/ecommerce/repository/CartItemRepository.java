package com.ooad.ecommerce.repository;

import com.ooad.ecommerce.model.Cart;
import com.ooad.ecommerce.model.CartItem;
import com.ooad.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    Optional<CartItem> findByCartAndProduct(Cart cart, Product product);
}
