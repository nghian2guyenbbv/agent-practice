package com.example.mcpclientserver.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mcp-client")
public class MCPClientController {
    private final ChatClient client;

    public MCPClientController(ChatClient.Builder clientBuilder, ToolCallbackProvider toolCallbackProvider) {
        this.client = clientBuilder
                .defaultTools(toolCallbackProvider)
                .build();
    }

    @GetMapping("/chat")
    public String sendMessageToMCPServer(@RequestParam("message") String message) {
        String response = client.prompt()
                .user(message)
                .call()
                .content();
        return "Response from MCP: " + response;
    }

}
