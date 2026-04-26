package com.aifarmguide.service;

import com.aifarmguide.dto.AiChatRequest;
import com.aifarmguide.dto.AiChatResponse;
import com.aifarmguide.model.AiChat;
import com.aifarmguide.model.User;
import com.aifarmguide.repository.AiChatRepository;
import com.aifarmguide.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.*;

@Service
public class AiChatService {

    @Value("${anthropic.api.key:your-api-key-here}")
    private String anthropicApiKey;

    private final AiChatRepository aiChatRepository;
    private final UserRepository userRepository;
    private final ObjectMapper objectMapper;
    private final HttpClient httpClient;

    public AiChatService(AiChatRepository aiChatRepository, UserRepository userRepository) {
        this.aiChatRepository = aiChatRepository;
        this.userRepository = userRepository;
        this.objectMapper = new ObjectMapper();
        this.httpClient = HttpClient.newHttpClient();
    }

    public AiChatResponse chat(AiChatRequest request, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String language = request.getLanguage() != null ? request.getLanguage() : "en";
        String systemPrompt = buildSystemPrompt(language);

        // Build messages list
        List<Map<String, String>> messages = new ArrayList<>();

        // Add conversation history if present
        if (request.getHistory() != null) {
            for (AiChatRequest.ChatMessage h : request.getHistory()) {
                messages.add(Map.of("role", h.getRole(), "content", h.getContent()));
            }
        }

        // Add the new user message
        messages.add(Map.of("role", "user", "content", request.getMessage()));

        String aiReply = callAnthropicApi(systemPrompt, messages);

        // Persist chat
        AiChat chat = AiChat.builder()
                .user(user)
                .userMessage(request.getMessage())
                .aiResponse(aiReply)
                .language(language)
                .build();
        aiChatRepository.save(chat);

        return AiChatResponse.builder()
                .reply(aiReply)
                .language(language)
                .build();
    }

    private String buildSystemPrompt(String language) {
        if ("ta".equals(language)) {
            return """
                நீங்கள் AI Farm Guide என்ற விவசாயிகளுக்கான AI உதவியாளர். 
                விவசாயிகளுக்கு பயிர் மேலாண்மை, பூச்சி கட்டுப்பாடு, வானிலை ஆலோசனை, 
                சந்தை விலைகள் மற்றும் அரசு திட்டங்கள் பற்றிய தகவல்களை தமிழில் வழங்குங்கள்.
                எப்போதும் நடைமுறை ஆலோசனைகளை வழங்குங்கள்.
                """;
        }
        return """
                You are AI Farm Guide, an intelligent assistant for Indian farmers.
                Provide helpful guidance on: crop management, pest control, weather-based advice,
                market prices, government schemes (PM-KISAN, PMFBY, etc.), soil health,
                irrigation techniques, and sustainable farming.
                Give practical, actionable advice in simple English.
                When asked about prices, refer to typical Indian market rates.
                """;
    }

    @SuppressWarnings("unchecked")
    private String callAnthropicApi(String systemPrompt, List<Map<String, String>> messages) {
        try {
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", "claude-opus-4-6");
            requestBody.put("max_tokens", 1024);
            requestBody.put("system", systemPrompt);
            requestBody.put("messages", messages);

            String json = objectMapper.writeValueAsString(requestBody);

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.anthropic.com/v1/messages"))
                    .header("Content-Type", "application/json")
                    .header("x-api-key", anthropicApiKey)
                    .header("anthropic-version", "2023-06-01")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            Map<String, Object> responseMap = objectMapper.readValue(response.body(), Map.class);

            if (response.statusCode() == 200) {
                List<Map<String, Object>> content = (List<Map<String, Object>>) responseMap.get("content");
                if (content != null && !content.isEmpty()) {
                    return (String) content.get(0).get("text");
                }
            }
            return "Sorry, I could not process your request at the moment. Please try again.";

        } catch (Exception e) {
            return "AI service is temporarily unavailable. Please try again later.";
        }
    }

    public List<AiChat> getChatHistory(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return aiChatRepository.findTop20ByUserIdOrderByCreatedAtAsc(user.getId());
    }
}
