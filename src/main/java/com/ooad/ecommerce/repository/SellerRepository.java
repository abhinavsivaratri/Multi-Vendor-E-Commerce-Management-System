package com.ooad.ecommerce.repository;

import com.ooad.ecommerce.enums.SellerStatus;
import com.ooad.ecommerce.model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SellerRepository extends JpaRepository<Seller, Long> {
    Optional<Seller> findByEmail(String email);
    List<Seller> findBySellerStatus(SellerStatus status);
}
