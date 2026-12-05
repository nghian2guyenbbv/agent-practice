package com.example.supervisoragent.services;

import com.example.supervisoragent.model.OrderEntity;
import com.example.supervisoragent.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public OrderEntity getOrderStatus(String orderId) {
        return orderRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));
    }


    public OrderEntity cancelOrder(String orderId) {
        OrderEntity order = getOrderStatus(orderId);
        String status = order.getStatus();
        if ("SHIPPED".equalsIgnoreCase(status) || "DELIVERED".equalsIgnoreCase(status)) {
            throw new IllegalStateException("Order " + orderId + " cannot be cancelled because it is already " + status);
        }
        if ("CANCELLED".equalsIgnoreCase(status)) {
            throw new IllegalStateException("Order " + orderId + " is already cancelled");
        }
        order.setStatus("CANCELLED");
        order.setExpectedDelivery(null);
        return orderRepository.save(order);
    }
}
