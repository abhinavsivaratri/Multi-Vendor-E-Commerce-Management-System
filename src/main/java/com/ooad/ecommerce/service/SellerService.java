package com.ooad.ecommerce.service;

import com.ooad.ecommerce.enums.SellerStatus;
import com.ooad.ecommerce.model.Seller;
import com.ooad.ecommerce.repository.SellerRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SellerService {

    private final SellerRepository sellerRepository;
    private final PasswordEncoder passwordEncoder;

    public SellerService(SellerRepository sellerRepository, PasswordEncoder passwordEncoder) {
        this.sellerRepository = sellerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Seller registerSeller(Seller seller) {
        seller.setEmail(normalizeEmail(seller.getEmail()));
        seller.setPassword(passwordEncoder.encode(seller.getPassword()));
        seller.setRole("SELLER");
        seller.setSellerStatus(SellerStatus.PENDING);
        return sellerRepository.save(seller);
    }

    public Optional<Seller> findByEmail(String email) {
        return sellerRepository.findByEmail(normalizeEmail(email));
    }

    public Optional<Seller> findById(Long id) {
        return sellerRepository.findById(id);
    }

    public List<Seller> findByStatus(SellerStatus status) {
        return sellerRepository.findBySellerStatus(status);
    }

    public Seller updateSeller(Seller seller) {
        return sellerRepository.save(seller);
    }

    public List<Seller> getAllSellers() {
        return sellerRepository.findAll();
    }

    public void approveSeller(Long sellerId) {
        Optional<Seller> seller = sellerRepository.findById(sellerId);
        if (seller.isPresent()) {
            seller.get().setSellerStatus(SellerStatus.APPROVED);
            sellerRepository.save(seller.get());
        }
    }

    public void rejectSeller(Long sellerId) {
        Optional<Seller> seller = sellerRepository.findById(sellerId);
        if (seller.isPresent()) {
            seller.get().setSellerStatus(SellerStatus.REJECTED);
            sellerRepository.save(seller.get());
        }
    }

    private String normalizeEmail(String email) {
        return email == null ? null : email.trim().toLowerCase();
    }
}
