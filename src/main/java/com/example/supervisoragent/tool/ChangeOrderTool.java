package com.example.supervisoragent.tool;

import com.example.supervisoragent.repository.OrderRepository;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import java.util.Set;
import org.springframework.stereotype.Component;

@Component
public class ChangeOrderTool {
    private static final Set<String> ALLOWED_STATUSES = Set.of("PROCESSING", "SHIPPED", "DELIVERED", "CANCELLED");

    private final OrderRepository orderRepository;


    public ChangeOrderTool(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Tool("Update the status of an order. Allowed statuses: PROCESSING, SHIPPED, DELIVERED, CANCELLED")
    public String changeOrderStatus(@P("The new order status") String status,
                                    @P("The order ID, e.g. ORD-1001") String orderId) {
        String newStatus = status == null ? "" : status.trim().toUpperCase();
        if (!ALLOWED_STATUSES.contains(newStatus)) {
            return "Invalid status '" + status + "'. Allowed statuses: " + ALLOWED_STATUSES;
        }
        return orderRepository.findByOrderId(orderId)
                .map(order -> {
                    order.setStatus(newStatus);
                    orderRepository.save(order);
                    return "Order " + orderId + " status updated to " + newStatus;
                })
                .orElse("Order not found: " + orderId);
    }
}
