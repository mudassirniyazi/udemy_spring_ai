package com.eazybytes.opensi.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatController {

        private ChatClient chatClient;

         public ChatController(ChatClient.Builder builder) {
            this.chatClient = builder.build();
        }


    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
           String response = chatClient.prompt().user(message).call().content();
        return "Hello from OpenAI Chat Controller! You said: " + message + " Response: " + response;
    }

}
