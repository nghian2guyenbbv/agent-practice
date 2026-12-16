package com.example.itmcpserver;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SupportChatConfiguration {

    @Bean
    ChatClient supportChatClient(ChatClient.Builder builder, ITSupportTicketTool ticketTool) {
        return builder
                .defaultSystem("You are an IT support assistant. Help users troubleshoot IT issues. " +
                        "Create a support ticket when the user asks to report or escalate an issue. " +
                        "Only add a comment when the user provides a ticket ID and asks to add a comment.")
                .defaultTools(ticketTool)
                .build();
    }
}
