package com.formation.chatbot.controller;

/**
 * =============================================
 *  ÉTAPE 1 - Premier endpoint IA (le plus simple)
 *  Vidéo : 5:00 - 9:00
 * =============================================
 *
 *  Ce controller montre la magie de Spring AI :
 *  un chatbot IA fonctionnel en ~15 lignes de code !
 */

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

//@RestController  // Décommenter pour activer cette version
public class v1_ChatControllerSimple {

    private final ChatClient chatClient;

    public v1_ChatControllerSimple(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    /**
     * Endpoint basique : envoie un message à l'IA et retourne la réponse.
     *
     * Test : http://localhost:8089/chat?message=Explique-moi les microservices en 3 phrases
     */
    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }
}
