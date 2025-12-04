package com.github.dingdaoyi.milvusdemoboot.controller;

import com.github.dingdaoyi.milvusdemoboot.service.ChatService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
@AllArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @Operation(summary = "与AI进行对话")
    @PostMapping("/ask")
    public ResponseEntity<String> ask(@RequestParam String question) {
        String response = chatService.askQuestion(question);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "与AI进行RAG增强对话")
    @PostMapping("/ask-rag")
    public ResponseEntity<String> askWithRag(@RequestParam String question) {
        String response = chatService.askQuestionWithRag(question);
        return ResponseEntity.ok(response);
    }
}