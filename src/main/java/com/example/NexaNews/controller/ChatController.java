package com.example.NexaNews.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.NexaNews.dto.ChatRequest;
import com.example.NexaNews.dto.ChatResponse;
import com.example.NexaNews.service.ChatService;

/**
 * Controller para chat com IA
 * ROTA PROTEGIDA - requer autenticação Firebase
 * (por enquanto sem segurança, será implementada depois)
 */
@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")
public class ChatController {
    
    private final ChatService chatService;
    
    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }
    
    /**
     * POST /api/chat
     * Faz pergunta para a IA sobre uma notícia específica
     * Body: { "newsId": "1", "question": "Como isso afeta o Bitcoin?" }
     */
    @PostMapping
    public ResponseEntity<ChatResponse> askQuestion(@RequestBody ChatRequest request) {
        ChatResponse response = chatService.askQuestion(request.getNewsId(), request.getQuestion());
        return ResponseEntity.ok(response);
    }
}
