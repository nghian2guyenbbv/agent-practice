package com.example.mcpserverwebmvc.tool;

import com.example.mcpserverwebmvc.model.Order;
import com.example.mcpserverwebmvc.service.OrderService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class OrderTool {

    private final RestClient restClient;
    private final OrderService orderService;

    public OrderTool(@Value("${order.api.base-url:http://localhost:${server.port:8080}}") String baseUrl, OrderService orderService) {
        this.restClient = RestClient.builder().baseUrl(baseUrl).build();
        this.orderService = orderService;
    }

    @Tool(name = "searchOrder", description = "search the exiting order by its numeric order ID")
    public OrderSearchResult searchOrder(@ToolParam(description = "Numeric order ID, e.g. 123") long orderId) {
        return restClient.get()
                .uri("/api/orders/{id}", orderId)
                .exchange((req, res)
                        -> res.getStatusCode().is2xxSuccessful()
                        ? new OrderSearchResult(true, res.bodyTo(Order.class), "Order found")
                        : new OrderSearchResult(false, null, "Order " + orderId + " not found"));
    }


    @Tool(name = "createOrder", description = "create the order and return the new order ID")
    public OrderSearchResult createOrder(@ToolParam(description = "product name") String productName,
                                         @ToolParam(description = "product quantity") Integer quantity, @ToolParam String customer) {
        var newOrder = orderService.createOrder(productName, quantity, customer);
        return new OrderSearchResult(true, newOrder, "order created with id" + newOrder.getOrderId());

    }

    @Tool(name = "getAllOrders", description = "return all existing orders")
    public java.util.List<Order> getAllOrders() {
        return orderService.findAll();
    }

    @Tool(name = "updateOrder", description = "update an existing order by its numeric order ID; only provided fields are changed")
    public OrderSearchResult updateOrder(@ToolParam(description = "Numeric order ID, e.g. 123") long orderId,
                                         @ToolParam(description = "new product name", required = false) String productName,
                                         @ToolParam(description = "new product quantity", required = false) Integer quantity,
                                         @ToolParam(description = "new customer", required = false) String customer) {
        return orderService.updateOrder(orderId, productName, quantity, customer)
                .map(order -> new OrderSearchResult(true, order, "Order " + orderId + " updated"))
                .orElseGet(() -> new OrderSearchResult(false, null, "Order " + orderId + " not found"));
    }

    @Tool(name = "deleteOrder", description = "delete the existing order by its numeric order ID")
    public DeleteOrderResult deleteOrder(@ToolParam(description = "Numeric order ID, e.g. 123") long orderId) {
        boolean deleted = orderService.deleteById(orderId);
        return new DeleteOrderResult(deleted, deleted ? "Order " + orderId + " deleted" : "Order " + orderId + " not found");
    }

    public record DeleteOrderResult(boolean deleted, String message) {
    }

    public record OrderSearchResult(boolean found, Order order, String message) {
    }
}
