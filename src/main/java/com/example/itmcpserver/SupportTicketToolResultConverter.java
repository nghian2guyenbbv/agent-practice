package com.example.itmcpserver;

import org.springframework.ai.tool.execution.DefaultToolCallResultConverter;
import org.springframework.ai.tool.execution.ToolCallResultConverter;

import java.lang.reflect.Type;

public class SupportTicketToolResultConverter implements ToolCallResultConverter {

    private final DefaultToolCallResultConverter defaultConverter = new DefaultToolCallResultConverter();

    @Override
    public String convert(Object result, Type returnType) {
        if (result instanceof SupportTicket ticket) {
            return "Created support ticket %d for %s. Issue: %s"
                    .formatted(ticket.getId(), ticket.getEmail(), ticket.getDescription());
        }
        return defaultConverter.convert(result, returnType);
    }
}
