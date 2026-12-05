package com.example.supervisoragent.agent;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface OrderAgent {
    @UserMessage("""
            The customer request is:
            {{request}}
            Extract the order ID from the request.
            Use the available tool to get the real order details.
            Return the complete order details only.
            """)
    @Agent(outputKey = "orderDetails",
    description = """
            Use this agent when the user wants order status, order information,
            delivery information or order details
            """)
    String getOrderDetail(@V("request") String request);
}
