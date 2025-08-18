package com.san.ai.spring.service;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.stereotype.Service;

import com.san.ai.spring.model.ChatRequest;
import com.san.ai.spring.model.ChatResponse;

@Service
public class ChatService {
    
    private final ChatClient chatClient;
    private final MessageWindowChatMemory chatMemory;
    private final VectorStoreService vectorStoreService;
    
    public ChatService(ChatClient chatClient, MessageWindowChatMemory chatMemory,
                       VectorStoreService vectorStoreService) {
        this.chatClient = chatClient;
        this.chatMemory = chatMemory;
        this.vectorStoreService = vectorStoreService;
    }
    
    public ChatResponse generateResponse(ChatRequest chatRequest) {
        String userMessage = chatRequest.getMessage();
        System.out.println("Received user message: " + userMessage);
        // Query the in-memory vector store for relevant documents.
        List<?> relevantDocs = vectorStoreService.search(userMessage);
        
        // Build an augmented prompt (here we simply append the content of matching docs).
        StringBuilder augmentedPrompt = new StringBuilder(userMessage);
        relevantDocs.forEach(doc -> {
            augmentedPrompt.append("\n\nContext: ");
            augmentedPrompt.append(doc.toString());
        });
        
        String responseText;
        try {
            responseText = chatClient.prompt()
                    .user(augmentedPrompt.toString())
                    .advisors(a -> a.param("conversationId", "default"))
                    .call()
                    .content();
            if (responseText == null || responseText.trim().isEmpty()) {
                responseText = "Sorry, I couldn't generate a response.";
            }
        } catch (Exception e) {
            responseText = "Error: " + e.getMessage();
        }
        
        return new ChatResponse(responseText);
    }
}
