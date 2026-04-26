package com.aifarmguide.dto;

import lombok.*;
import java.util.List;

@Data
public class AiChatRequest {
    private String message;
    private String language = "en";
    private List<ChatMessage> history;

    @Data
    public static class ChatMessage {
        private String role; // "user" or "assistant"
        private String content;
    }
}
