package com.ooad.ecommerce.repository;

import com.ooad.ecommerce.enums.OrderStatus;
import com.ooad.ecommerce.model.Customer;
import com.ooad.ecommerce.model.Order;
import com.ooad.ecommerce.model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomer(Customer customer);
    List<Order> findBySeller(Seller seller);
    List<Order> findByStatus(OrderStatus status);
    List<Order> findByCustomerOrderByOrderDateDesc(Customer customer);
}
