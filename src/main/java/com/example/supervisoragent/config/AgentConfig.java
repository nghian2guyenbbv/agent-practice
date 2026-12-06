package com.example.supervisoragent.config;

import com.example.supervisoragent.agent.*;
import com.example.supervisoragent.tool.ChangeOrderTool;
import com.example.supervisoragent.tool.OrderTool;
import com.example.supervisoragent.tool.RefundTool;
import com.example.supervisoragent.tool.ShippingTool;
import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.agentic.supervisor.SupervisorAgent;
import dev.langchain4j.agentic.supervisor.SupervisorResponseStrategy;
import dev.langchain4j.model.chat.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AgentConfig {
    @Bean
    public OrderAgent orderAgent(ChatModel chatModel, OrderTool orderTools) {
        return AgenticServices.agentBuilder(OrderAgent.class)
                .chatModel(chatModel)
                .tools(orderTools).outputKey("orderDetails")
                .build();
    }

    @Bean
    public RefundAgent refundAgent(ChatModel chatModel, RefundTool refundTool) {
        return AgenticServices.agentBuilder(RefundAgent.class).chatModel(chatModel).tools(refundTool).outputKey("refundDecision").build();
    }

    @Bean
    public ResponseAgent responseAgent(ChatModel chatModel) {
        return AgenticServices.agentBuilder(ResponseAgent.class).chatModel(chatModel).outputKey("finalResponse").build();
    }

    @Bean
    public ShippingAgent shippingAgent(ChatModel chatModel, ShippingTool shippingTool) {
        return AgenticServices.agentBuilder(ShippingAgent.class).chatModel(chatModel).tools(shippingTool).outputKey("shippingDetails").build();
    }

    @Bean
    public ChangeOrderStatusAgent changeStatusAgent(ChatModel chatModel, ChangeOrderTool changeOrderTool){
        return AgenticServices.agentBuilder(ChangeOrderStatusAgent.class)
                .chatModel(chatModel)
                .tools(changeOrderTool)
                .build();
    }

    @Bean
    public SupervisorAgent supervisorAgent(ChatModel chatModel, ChangeOrderStatusAgent changeOrderStatusAgent, OrderAgent orderAgent, RefundAgent refundAgent, ResponseAgent responseAgent, ShippingAgent shippingAgent) {

        return AgenticServices.supervisorBuilder()
                .chatModel(chatModel)
                .subAgents(orderAgent, refundAgent
                        , responseAgent,changeOrderStatusAgent,
                        shippingAgent)
                .responseStrategy(SupervisorResponseStrategy.LAST)
                .build();
    }
}
