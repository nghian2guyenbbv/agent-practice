package com.example.supervisoragent.repository;

import com.example.supervisoragent.model.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
    Optional<OrderEntity> findByOrderId(String orderId);

    @Query("update OrderEntity o set o.status = :status  where o.orderId = :orderId")
    @Modifying
    void updateOrderStatusByOrderId(String orderStatus, String orderId);
}
