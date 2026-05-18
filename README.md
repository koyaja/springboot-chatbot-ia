# 🤖 Spring Boot + IA : Chatbot Intelligent avec Spring AI

> Code source de la vidéo YouTube : **"Spring Boot + IA : Crée ton Chatbot Intelligent en 20 minutes avec Spring AI"**
>
> Chaîne : **FORMATION SPRING BOOT COMPLETE**

---

## 🚀 Ce que tu vas apprendre

- Intégrer **Spring AI** dans un projet Spring Boot
- Créer un **chatbot connecté à OpenAI** (GPT-4o)
- Personnaliser les réponses avec un **System Prompt**
- Ajouter la **mémoire de conversation**
- Activer le **streaming en temps réel** (comme ChatGPT)
- Construire une **interface web** complète

---

## 📋 Prérequis

- **Java 21+** installé
- **Maven 3.9+** installé
- Une **clé API OpenAI** ([obtenir ici](https://platform.openai.com/api-keys))

---

## ⚡ Démarrage rapide

### 1. Clone le projet

```bash
git clone https://github.com/TON-PSEUDO/springboot-chatbot-ia.git
cd springboot-chatbot-ia
```

### 2. Configure ta clé API

```bash
# Linux / macOS
export OPENAI_API_KEY=sk-xxxxxxxxxxxxxxxxxxxxxxxx

# Windows (PowerShell)
$env:OPENAI_API_KEY="sk-xxxxxxxxxxxxxxxxxxxxxxxx"
```

### 3. Lance l'application

```bash
mvn spring-boot:run
```

### 4. Teste !

- **Interface Web** : http://localhost:8089
- **API REST** : http://localhost:8089/api/chat?message=Bonjour
- **Streaming** : http://localhost:8089/api/chat/stream?message=Explique Spring Boot

---

## 📁 Structure du projet

```
src/main/java/com/formation/chatbot/
├── ChatbotApplication.java              # Point d'entrée
├── config/
│   └── WebConfig.java                   # CORS + routing
└── controller/
    ├── v1_ChatControllerSimple.java     # Étape 1 : Endpoint basique
    ├── v2_ChatControllerSystemPrompt.java # Étape 2 : + System Prompt
    ├── v3_ChatControllerMemory.java     # Étape 3 : + Mémoire
    └── ChatController.java             # Version finale complète
```

### Comment suivre les étapes de la vidéo

Chaque fichier `v1_`, `v2_`, `v3_` correspond à une étape de la vidéo.
Pour tester une version spécifique :

1. Commente `@RestController` dans `ChatController.java`
2. Décommente `@RestController` dans la version souhaitée
3. Relance l'application

---

## 🔧 Configuration avancée

### Changer de modèle IA

Dans `application.properties` :

```properties
# GPT-4o (le plus intelligent)
spring.ai.openai.chat.options.model=gpt-4o

# GPT-4o-mini (moins cher, rapide)
spring.ai.openai.chat.options.model=gpt-4o-mini

# GPT-3.5-turbo (le moins cher)
spring.ai.openai.chat.options.model=gpt-3.5-turbo
```

### Utiliser un autre fournisseur (Anthropic, Mistral, Ollama...)

Spring AI supporte de nombreux fournisseurs. Remplace la dépendance dans `pom.xml` :

```xml
<!-- Pour Anthropic Claude -->
<dependency>
    <groupId>org.springframework.ai</groupId>
    <artifactId>spring-ai-anthropic-spring-boot-starter</artifactId>
</dependency>

<!-- Pour Ollama (IA locale, gratuite) -->
<dependency>
    <groupId>org.springframework.ai</groupId>
    <artifactId>spring-ai-ollama-spring-boot-starter</artifactId>
</dependency>
```

---

## 📺 Prochaines vidéos de la série

1. **Spring Boot + RAG** : Fais parler tes PDFs avec Spring AI
2. **Spring Boot + Function Calling** : Donne des super-pouvoirs à ton IA
3. **Spring Boot + Ollama** : IA en local sans payer d'API
4. **Spring Boot + Virtual Threads** : Performance x10 avec Java 21
5. **Spring Boot + GraalVM Native** : Démarrage en 0.1s

---

## ⭐ Soutiens la chaîne

Si ce projet t'a aidé :
- **Like** la vidéo
- **Abonne-toi** à la chaîne
- **Star** ce repo GitHub
- **Partage** avec tes collègues développeurs

---

## 📝 Licence

MIT - Utilise ce code librement pour apprendre et créer tes propres projets !
