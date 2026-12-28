package com.javatechie.controller;

import com.javatechie.tool.RealtimeDataTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tool")
public class OpenAiToolController {

    private final ChatClient chatClient;
    private final RealtimeDataTool realtimeDataTool;

    public OpenAiToolController(ChatClient chatClient, RealtimeDataTool realtimeDataTool) {
        this.chatClient = chatClient;
        this.realtimeDataTool = realtimeDataTool;
    }

    @GetMapping
    public String tool(@RequestParam String message) {
        return chatClient.prompt()
                .user(message)
                .tools(realtimeDataTool)
                .call()
                .content();
    }
}
