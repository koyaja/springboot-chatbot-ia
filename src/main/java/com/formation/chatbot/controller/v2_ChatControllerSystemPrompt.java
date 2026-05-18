package com.formation.chatbot.controller;

/**
 * =============================================
 *  ÉTAPE 2 - Avec System Prompt personnalisé
 *  Vidéo : 9:00 - 11:30
 * =============================================
 *
 *  On ajoute un System Prompt pour transformer
 *  notre chatbot en assistant expert Spring Boot
 *  qui répond en français avec des exemples de code.
 */

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

//@RestController  // Décommenter pour activer cette version
public class v2_ChatControllerSystemPrompt {

    private final ChatClient chatClient;

    private static final String SYSTEM_PROMPT = """
            Tu es un expert Spring Boot et développeur Java senior.
            Tu réponds TOUJOURS en français.
            Quand c'est pertinent, tu donnes des exemples de code Java.
            Tu es pédagogue, clair et concis.
            Tu utilises des analogies simples pour expliquer les concepts complexes.
            """;

    public v2_ChatControllerSystemPrompt(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    /**
     * Endpoint avec System Prompt : l'IA se comporte comme un expert Spring Boot.
     *
     * Test : http://localhost:8080/chat?message=C'est quoi l'injection de dépendances ?
     */
    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        return chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(message)
                .call()
                .content();
    }
}
