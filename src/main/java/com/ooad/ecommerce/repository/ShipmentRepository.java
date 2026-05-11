package com.ooad.ecommerce.repository;

import com.ooad.ecommerce.model.Shipment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShipmentRepository extends JpaRepository<Shipment, Long> {
}
