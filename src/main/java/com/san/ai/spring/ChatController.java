//package com.san.ai.spring;
//
//import java.util.Map;
//
//import org.springframework.ai.chat.client.ChatClient;
//import org.springframework.ai.chat.memory.MessageWindowChatMemory;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/api/chat/dialog")
//@CrossOrigin
//public class ChatController {
//    private final ChatClient chatClient;
//    private final MessageWindowChatMemory chatMemory;
//
//    public ChatController(ChatClient chatClient, MessageWindowChatMemory chatMemory) {
//        this.chatClient = chatClient;
//        this.chatMemory = chatMemory;
//    }
//
//
//    @PostMapping
//    public Map<String, String> chat(@RequestBody Map<String, String> payload) {
//        String userMessage = payload.get("message");
//        String response;
//        try {
//            response = chatClient.prompt()
//                    .user(userMessage)
//                    .advisors(a -> a.param("conversationId", "default"))
//                    .call()
//                    .content();
//            if (response == null || response.trim().isEmpty()) {
//                response = "Sorry, I couldn't generate a response.";
//            }
//        } catch (Exception e) {
//            response = "Error: " + e.getMessage();
//        }
//        return Map.of("response", response);
//    }
//}