package com.formation.chatbot.controller;

/**
 * =============================================
 *  ÉTAPE 3 - Avec Mémoire de Conversation
 *  Vidéo : 11:30 - 15:00
 * =============================================
 *
 *  On ajoute la mémoire pour que le chatbot se
 *  souvienne du contexte de la conversation.
 *
 *  Démo :
 *    1. /chat?message=Qu'est-ce que JPA ?
 *    2. /chat?message=Donne-moi un exemple
 *       → Il sait qu'on parle de JPA !
 */

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.InMemoryChatMemory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.ai.chat.client.advisor.AbstractChatMemoryAdvisor.CHAT_MEMORY_CONVERSATION_ID_KEY;

//@RestController  // Décommenter pour activer cette version
public class v3_ChatControllerMemory {

    private final ChatClient chatClient;

    private static final String SYSTEM_PROMPT = """
            Tu es un expert Spring Boot et développeur Java senior.
            Tu réponds TOUJOURS en français.
            Quand c'est pertinent, tu donnes des exemples de code Java.
            Tu es pédagogue, clair et concis.
            """;

    public v3_ChatControllerMemory(ChatClient.Builder builder) {
        // On crée la mémoire en mémoire (RAM)
        InMemoryChatMemory chatMemory = new InMemoryChatMemory();

        this.chatClient = builder
                .defaultAdvisors(new MessageChatMemoryAdvisor(chatMemory))
                .build();
    }

    /**
     * Endpoint avec mémoire de conversation.
     * Le paramètre sessionId permet de gérer plusieurs conversations en parallèle.
     *
     * Test :
     *   http://localhost:8080/chat?message=Qu'est-ce que JPA ?&sessionId=user1
     *   http://localhost:8080/chat?message=Donne-moi un exemple&sessionId=user1
     *   → Le chatbot se souvient du contexte !
     */
    @GetMapping("/chat")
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
}
