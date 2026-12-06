package com.example.supervisoragent.agent;

import com.example.supervisoragent.agent.key.OrderDetails;
import com.example.supervisoragent.agent.key.RefundDecision;
import com.example.supervisoragent.agent.key.ShippingDetails;
import dev.langchain4j.agentic.Agent;
import dev.langchain4j.agentic.declarative.K;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface ResponseAgent {
    @UserMessage("""
            Original customer request:
            {{request}}
            Order details:
            {{orderDetails}}
            Shipping Detail:
            {{shippingDetails}}
            Refund decision:
            {{refundDecision}}
            Answer the exact user question.
            Important:
            - Include every detail explicitly requested by user
            - If the user asks for tracking number, include the tracking number
            - If information is not available, do not invent
            - Do not mention refund information unless the user asked about refunds
            """)
    @Agent(outputKey = "finalResponse",
    description = """
            Create the final customer response using available order, shipping and refund information
            """)
    String createResponse(@V("request") String request,
                          @K(OrderDetails.class) String orderDetails,
                          @K(ShippingDetails.class) String shippingDetails,
                          @K(RefundDecision.class) String refundDecision);
}
