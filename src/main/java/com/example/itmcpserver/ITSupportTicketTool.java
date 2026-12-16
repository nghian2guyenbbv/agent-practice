package com.example.itmcpserver;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.ai.tool.execution.DefaultToolCallResultConverter;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ITSupportTicketTool {

    private final SupportTicketService service;

    @Tool(
            name = "create_support_ticket",
            description = "Create a support ticket after the user asks to report or escalate an IT issue. " +
                    "Collect the issue description and user's email address.",
            returnDirect = false,
            requiresConfirmation = false,
            resultConverter = SupportTicketToolResultConverter.class)
    public SupportTicket createTicket(
            @ToolParam(description = "Issue description") String description,
            @ToolParam(description = "User email") String email) {
        return service.createSupportTicket(description, email);
    }

    @Tool(
            name = "add_support_ticket_comment",
            description = "Add a user-provided update to an existing support ticket. " +
                    "Use only when the user supplies the ticket ID and comment text.",
            returnDirect = false,
            requiresConfirmation = false,
            resultConverter = DefaultToolCallResultConverter.class)
    public String addComment(
            @ToolParam(description = "Support ticket ID") Long id,
            @ToolParam(description = "Comment to add") String comment) {
        return service.addComment(id, comment);
    }
}
