package com.ooad.ecommerce.service;

import com.ooad.ecommerce.model.Coupon;
import com.ooad.ecommerce.repository.CouponRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class CouponService {

    private final CouponRepository couponRepository;

    public CouponService(CouponRepository couponRepository) {
        this.couponRepository = couponRepository;
    }

    public Optional<Coupon> validateCoupon(String code, double orderValue) {
        Optional<Coupon> coupon = couponRepository.findByCodeAndActiveTrue(code);
        if (coupon.isPresent() && coupon.get().getMinOrderValue() <= orderValue) {
            return coupon;
        }
        return Optional.empty();
    }

    public Coupon getCouponByCode(String code) {
        return couponRepository.findByCodeAndActiveTrue(code).orElse(null);
    }

    public double calculateDiscount(double amount, Coupon coupon) {
        return amount * (coupon.getDiscountPercent() / 100.0);
    }
}
