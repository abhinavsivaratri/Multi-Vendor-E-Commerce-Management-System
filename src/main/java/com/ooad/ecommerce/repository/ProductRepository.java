package com.ooad.ecommerce.repository;

import com.ooad.ecommerce.model.Product;
import com.ooad.ecommerce.model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByActiveTrue();
    List<Product> findBySeller(Seller seller);
    List<Product> findByActiveTrueAndPriceBetween(double min, double max);
}
