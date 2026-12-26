package com.javarsity.genailabs.gemma.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/gemma")
public class GemmaController {

    private final ChatClient chatClient;

    public GemmaController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/prompt")
    public String getResponseFromGemma(@RequestParam("prompt") String prompt) {
        // Logic to interact with the Gemma API and get a response based on the prompt
        return chatClient.prompt().user(prompt).call().content();
    }
}
