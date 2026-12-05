package com.example.supervisoragent.tool;

import com.example.supervisoragent.repository.RefundPolicyRepository;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;

@Component
public class RefundTool {

    private final RefundPolicyRepository repository;

    public RefundTool(RefundPolicyRepository repository) {
        this.repository = repository;
    }

    @Tool("Check whether an order is eligible for a refund based on its current order status (e.g. PROCESSING, SHIPPED, DELIVERED, CANCELLED)")
    public String checkRefundEligibility(@P("The current order status") String orderStatus) {

        System.out.println("Refund service -> checking status");
        return repository.findByOrderStatusIgnoreCase(orderStatus)
                .orElseThrow(()-> new RuntimeException(" Cant found order with this status "+orderStatus)).toString();

    }
}
