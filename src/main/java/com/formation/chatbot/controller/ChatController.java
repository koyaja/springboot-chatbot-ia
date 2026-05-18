package com.formation.chatbot.controller;

/**
 * =============================================
 *  VERSION FINALE - Toutes les fonctionnalités
 *  Vidéo : Version complète avec streaming
 * =============================================
 *
 *  Ce controller combine TOUT :
 *  ✅ System Prompt personnalisé
 *  ✅ Mémoire de conversation
 *  ✅ Réponse classique (synchrone)
 *  ✅ Réponse en streaming (temps réel)
 *  ✅ Endpoint pour l'interface web
 */

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.InMemoryChatMemory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import static org.springframework.ai.chat.client.advisor.AbstractChatMemoryAdvisor.CHAT_MEMORY_CONVERSATION_ID_KEY;

@RestController
public class ChatController {

    private final ChatClient chatClient;

    private static final String SYSTEM_PROMPT = """
            Tu es un expert Spring Boot et développeur Java senior.
            Tu réponds TOUJOURS en français.
            Quand c'est pertinent, tu donnes des exemples de code Java.
            Tu es pédagogue, clair et concis.
            Tu utilises des analogies simples pour expliquer les concepts complexes.
            Si on te pose une question hors du domaine Java/Spring, tu peux quand même
            répondre mais tu ramènes subtilement la conversation vers Spring Boot.
            """;

    public ChatController(ChatClient.Builder builder) {
        InMemoryChatMemory chatMemory = new InMemoryChatMemory();

        this.chatClient = builder
                .defaultAdvisors(new MessageChatMemoryAdvisor(chatMemory))
                .build();
    }

    // ================================================
    //  ENDPOINT 1 : Réponse classique (synchrone)
    // ================================================

    /**
     * Envoie un message et reçoit la réponse complète d'un coup.
     *
     * Test : GET http://localhost:8080/api/chat?message=Qu'est-ce que Spring Boot ?
     */
    @GetMapping("/api/chat")
    public String chat(
            @RequestParam String message,
            @RequestParam(defaultValue = "default") String sessionId
    ) {
        return chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(message)
                .advisors(a -> a.param(CHAT_MEMORY_CONVERSATION_ID_KEY, sessionId))
                .call()
                .content();
    }

    // ================================================
    //  ENDPOINT 2 : Réponse en streaming (temps réel)
    // ================================================

    /**
     * Envoie un message et reçoit la réponse mot par mot, comme ChatGPT.
     * Utilise Server-Sent Events (SSE) pour le streaming.
     *
     * Test : GET http://localhost:8080/api/chat/stream?message=Explique les microservices
     */
    @GetMapping(value = "/api/chat/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> chatStream(
            @RequestParam String message,
            @RequestParam(defaultValue = "default") String sessionId
    ) {
        return chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(message)
                .advisors(a -> a.param(CHAT_MEMORY_CONVERSATION_ID_KEY, sessionId))
                .stream()
                .content();
    }

    // ================================================
    //  ENDPOINT 3 : Pour l'interface web (POST JSON)
    // ================================================

    /**
     * Endpoint POST pour l'interface web Thymeleaf.
     * Accepte du JSON et retourne du JSON.
     */
    @PostMapping("/api/chat")
    public ChatResponse chatPost(@RequestBody ChatRequest request) {
        String response = chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(request.message())
                .advisors(a -> a.param(CHAT_MEMORY_CONVERSATION_ID_KEY,
                        request.sessionId() != null ? request.sessionId() : "default"))
                .call()
                .content();

        return new ChatResponse(response);
    }

    // ================================================
    //  DTOs (Records Java)
    // ================================================

    public record ChatRequest(String message, String sessionId) {}
    public record ChatResponse(String response) {}
}
