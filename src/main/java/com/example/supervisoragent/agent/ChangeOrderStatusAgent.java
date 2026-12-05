package com.example.supervisoragent.agent;


import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface ChangeOrderStatusAgent {
    @UserMessage("""
            Customer request:
            {{request}}
            Extract orderId from customer request and use update order tool to update status
            """)

    @Agent(description = """
            use this agent when customer want to update the order status
            """)
    String updateStatus(@V("request") String request);
}
