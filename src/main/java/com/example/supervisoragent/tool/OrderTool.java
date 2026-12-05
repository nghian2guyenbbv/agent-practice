package com.example.supervisoragent.tool;

import com.example.supervisoragent.model.OrderEntity;
import com.example.supervisoragent.services.OrderService;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;

@Component
public class OrderTool {

    private final OrderService orderService;

    public OrderTool(OrderService orderService) {
        this.orderService = orderService;
    }

    @Tool("Get the current status and delivery information for an order")
    public OrderEntity getOrderStatus(@P("The order ID, e.g. ORD-1001") String orderId) {
        System.out.println("TOOL CALLED getOrderStatus");
        return orderService.getOrderStatus(orderId);
    }

    @Tool("Cancel an order that has not been shipped yet")
    public OrderEntity cancelOrder(@P("The order ID, e.g. ORD-1001") String orderId) {
        System.out.println("TOOL CALLED cancelOrder");
        return orderService.cancelOrder(orderId);
    }
}
