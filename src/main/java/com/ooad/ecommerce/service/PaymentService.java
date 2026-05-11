package com.ooad.ecommerce.service;

import com.ooad.ecommerce.enums.*;
import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.pattern.factory.PaymentFactory;
import com.ooad.ecommerce.pattern.strategy.PaymentStrategy;
import com.ooad.ecommerce.repository.*;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Uses Factory Pattern to create payment strategy.
 * PaymentFactory creates appropriate PaymentStrategy based on PymentType.
 */
@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public Payment processPayment(Order order, PaymentType paymentType) {
        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setPaymentType(paymentType);
        payment.setAmount(order.getTotalAmount());
        payment.setTransactionId("TXN-" + UUID.randomUUID().toString());
        payment.setPaymentDate(LocalDateTime.now());

        // Use Factory to create PaymentStrategy
        PaymentStrategy strategy = PaymentFactory.createPaymentStrategy(paymentType);

        // Process payment using the strategy
        if (strategy.processPayment(order.getTotalAmount())) {
            payment.setPaymentStatus(PaymentStatus.SUCCESS);
        } else {
            payment.setPaymentStatus(PaymentStatus.FAILED);
        }

        return paymentRepository.save(payment);
    }

    public Payment createPayment(Order order, PaymentType paymentType, double amount) {
        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setPaymentType(paymentType);
        payment.setAmount(amount);
        payment.setTransactionId("TXN-" + UUID.randomUUID().toString());
        payment.setPaymentDate(LocalDateTime.now());
        payment.setPaymentStatus(PaymentStatus.PENDING);
        return paymentRepository.save(payment);
    }

    public Payment findById(Long paymentId) {
        return paymentRepository.findById(paymentId).orElse(null);
    }
}
