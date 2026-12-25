package com.example.mcpserverwebmvc.service;

import com.example.mcpserverwebmvc.model.Order;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {

    private final Map<Long, Order> orders = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(123);

    public OrderService() {
        orders.put(123L, new Order(123L, "Alice", 1, "CREATED"));
    }

    public Optional<Order> findById(long id) {
        return Optional.ofNullable(orders.get(id));
    }

    public Order createOrder(String productName, int quatity, String customer) {
        var id = new Random().nextLong();
        var newOrder = new Order(id, productName, quatity, customer);
        orders.put(id, newOrder);
        return newOrder;
    }

    public java.util.List<Order> findAll() {
        return java.util.List.copyOf(orders.values());
    }

    public Optional<Order> updateOrder(long id, String productName, Integer quantity, String customer) {
        return Optional.ofNullable(orders.computeIfPresent(id, (key, order) -> {
            if (productName != null) {
                order.setProduct(productName);
            }
            if (quantity != null) {
                order.setQuantity(quantity);
            }
            if (customer != null) {
                order.setCustomer(customer);
            }
            return order;
        }));
    }

    public boolean deleteById(long id) {
        return orders.remove(id) != null;
    }

}
