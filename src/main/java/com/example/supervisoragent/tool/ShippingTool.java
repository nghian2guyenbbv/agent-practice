package com.example.supervisoragent.tool;

import com.example.supervisoragent.model.ShipmentTracking;
import com.example.supervisoragent.repository.ShipmentTrackingRepository;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class ShippingTool {

    private final ShipmentTrackingRepository repository;

    public ShippingTool(ShipmentTrackingRepository repository) {
        this.repository = repository;
    }

    @Tool("Get shipment tracking information (carrier, tracking number, location, estimated delivery, status) for an order ID")
    public String getShippingInfo(@P("The order ID, e.g. ORD-1001") String orderId) {

        ShipmentTracking tracking = repository.findByOrderId(orderId);
        System.out.println("SHIPMENT TOOL CALLED");
        if (tracking == null) {
            return "No shipment found for order " + orderId;
        }
        return """
                Order ID: %s
                Carrier: %s
                Tracking Number: %s
                Shipment Status: %s
                Current Location: %s
                Estimated Delivery: %s
                """
                .formatted(
                        tracking.getOrderId(),
                        tracking.getCarrier(),
                        tracking.getTrackingNumber(),
                        tracking.getShipmentStatus(),
                        tracking.getCurrentLocation(),
                        tracking.getEstimatedDelivery());
    }
}
