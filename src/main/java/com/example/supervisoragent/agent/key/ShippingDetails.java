package com.example.supervisoragent.agent.key;

import dev.langchain4j.agentic.declarative.TypedKey;

public class ShippingDetails implements TypedKey<String> {
    @Override
    public String name() {
        return "shippingDetails";
    }

    @Override
    public String defaultValue() {
        return "Not available";
    }
}
