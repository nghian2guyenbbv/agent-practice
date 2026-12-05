package com.example.supervisoragent.agent;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface ShippingAgent {
    @UserMessage("""
            Customer request:
            {{request}}
            Order details:
            {{orderDetails}}
            Extract the order ID and use the shipping tool to get the current shipment information.
            Return only shipping-related details (carrier, tracking number, location, estimated delivery, status).
            If no shipment is found, say so; do not invent information.
            """)
    @Agent(name = "shippingAgent",
            description = """
                    Use this agent for shipment tracking,
                    current location, carrier, delivery date and shipping delay questions""",
            outputKey = "shippingDetails")
    String shippingAgent(@V("request") String request, @V("orderDetails") String orderDetails);
}
