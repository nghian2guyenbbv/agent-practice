package com.example.supervisoragent.agent.key;

import dev.langchain4j.agentic.declarative.TypedKey;

public class OrderDetails implements TypedKey<String> {
    @Override
    public String name() {
        return "orderDetails";
    }

    @Override
    public String defaultValue() {
        return "Not available";
    }
}
