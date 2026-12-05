package com.example.supervisoragent.repository;

import com.example.supervisoragent.model.ShipmentTracking;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShipmentTrackingRepository extends JpaRepository<ShipmentTracking, Long> {
    ShipmentTracking findByOrderId(String orderId);
}
