package com.example.supervisoragent.agent.key;

import dev.langchain4j.agentic.declarative.TypedKey;

public class RefundDecision implements TypedKey<String> {
    @Override
    public String name() {
        return "refundDecision";
    }

    @Override
    public String defaultValue() {
        return "Not available";
    }
}
