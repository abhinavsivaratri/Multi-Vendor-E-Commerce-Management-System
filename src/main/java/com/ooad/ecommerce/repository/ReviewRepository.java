package com.ooad.ecommerce.repository;

import com.ooad.ecommerce.model.Product;
import com.ooad.ecommerce.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByProduct(Product product);
}
