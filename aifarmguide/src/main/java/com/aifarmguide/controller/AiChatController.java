package com.aifarmguide.controller;

import com.aifarmguide.dto.*;
import com.aifarmguide.model.AiChat;
import com.aifarmguide.service.AiChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ai")
public class AiChatController {

    @Autowired
    private AiChatService aiChatService;

    // POST /api/ai/chat
    @PostMapping("/chat")
    public ResponseEntity<ApiResponse<AiChatResponse>> chat(
            @RequestBody AiChatRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        AiChatResponse response = aiChatService.chat(request, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    // GET /api/ai/history
    @GetMapping("/history")
    public ResponseEntity<ApiResponse<List<AiChat>>> getChatHistory(
            @AuthenticationPrincipal UserDetails userDetails) {
        List<AiChat> history = aiChatService.getChatHistory(userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success(history));
    }
}
