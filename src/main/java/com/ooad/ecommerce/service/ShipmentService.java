package com.ooad.ecommerce.service;

import com.ooad.ecommerce.enums.DeliveryStatus;
import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.repository.ShipmentRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ShipmentService {

    private final ShipmentRepository shipmentRepository;

    public ShipmentService(ShipmentRepository shipmentRepository) {
        this.shipmentRepository = shipmentRepository;
    }

    public Shipment createShipment(Order order) {
        Shipment shipment = new Shipment();
        shipment.setOrder(order);
        shipment.setTrackingNumber("TRACK-" + UUID.randomUUID().toString());
        shipment.setDeliveryStatus(DeliveryStatus.NOT_SHIPPED);
        return shipmentRepository.save(shipment);
    }

    public void updateDeliveryStatus(Long shipmentId, DeliveryStatus status) {
        Shipment shipment = shipmentRepository.findById(shipmentId).orElse(null);
        if (shipment != null) {
            shipment.setDeliveryStatus(status);
            if (status == DeliveryStatus.DISPATCHED) {
                shipment.setShippedDate(LocalDateTime.now());
            } else if (status == DeliveryStatus.DELIVERED) {
                shipment.setDeliveredDate(LocalDateTime.now());
            }
            shipmentRepository.save(shipment);
        }
    }

    public Shipment findById(Long shipmentId) {
        return shipmentRepository.findById(shipmentId).orElse(null);
    }
}
