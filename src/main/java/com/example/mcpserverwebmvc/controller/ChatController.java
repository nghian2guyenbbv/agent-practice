package com.example.mcpserverwebmvc.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.ChatMemoryRepository;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatClient chatClient;
    private final ChatMemory chatMemory;
    private final ChatMemoryRepository chatMemoryRepository;

    public ChatController(ChatClient chatClient, ChatMemory chatMemory, ChatMemoryRepository chatMemoryRepository) {
        this.chatClient = chatClient;
        this.chatMemory = chatMemory;
        this.chatMemoryRepository = chatMemoryRepository;
    }

    @PostMapping
    public String chat(@RequestParam(defaultValue = "default") String conversationId, @RequestBody String message) {
        return chatClient.prompt()
                .user(message)
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))
                .call()
                .content();
    }

    @GetMapping("/conversations")
    public List<String> conversations() {
        return chatMemoryRepository.findConversationIds();
    }

    @GetMapping("/{conversationId}/messages")
    public List<MessageDto> messages(@PathVariable String conversationId) {
        var messages = chatMemory.get(conversationId);
        return IntStream.range(0, messages.size())
                .mapToObj(i -> new MessageDto(i, messages.get(i).getMessageType().name(), messages.get(i).getText()))
                .toList();
    }

    @PutMapping("/{conversationId}/messages/{index}")
    public ResponseEntity<MessageDto> updateMessage(@PathVariable String conversationId, @PathVariable int index,
                                                    @RequestBody String text) {
        var messages = new ArrayList<>(chatMemory.get(conversationId));
        if (index < 0 || index >= messages.size()) {
            return ResponseEntity.notFound().build();
        }
        var updated = withText(messages.get(index), text);
        messages.set(index, updated);
        chatMemoryRepository.saveAll(conversationId, messages);
        return ResponseEntity.ok(new MessageDto(index, updated.getMessageType().name(), updated.getText()));
    }

    @DeleteMapping("/{conversationId}")
    public ResponseEntity<Void> delete(@PathVariable String conversationId) {
        chatMemory.clear(conversationId);
        return ResponseEntity.noContent().build();
    }

    private static Message withText(Message original, String text) {
        return switch (original.getMessageType()) {
            case USER -> new UserMessage(text);
            case SYSTEM -> new SystemMessage(text);
            default -> new AssistantMessage(text);
        };
    }

    public record MessageDto(int index, String role, String text) {
    }
}
