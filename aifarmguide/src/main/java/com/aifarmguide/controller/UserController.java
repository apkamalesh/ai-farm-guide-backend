package com.aifarmguide.controller;

import com.aifarmguide.dto.ApiResponse;
import com.aifarmguide.model.User;
import com.aifarmguide.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // GET /api/user/profile
    @GetMapping("/profile")
    public ResponseEntity<ApiResponse<User>> getProfile(
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setPassword(null); // Never return password
        return ResponseEntity.ok(ApiResponse.success(user));
    }

    // PATCH /api/user/language
    @PatchMapping("/language")
    public ResponseEntity<ApiResponse<String>> updateLanguage(
            @RequestBody Map<String, String> body,
            @AuthenticationPrincipal UserDetails userDetails) {
        String lang = body.get("language");
        User user = userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setPreferredLanguage(lang);
        userRepository.save(user);
        return ResponseEntity.ok(ApiResponse.success("Language updated", lang));
    }

    // PATCH /api/user/profile
    @PatchMapping("/profile")
    public ResponseEntity<ApiResponse<User>> updateProfile(
            @RequestBody Map<String, String> body,
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (body.containsKey("fullName"))    user.setFullName(body.get("fullName"));
        if (body.containsKey("phoneNumber")) user.setPhoneNumber(body.get("phoneNumber"));
        if (body.containsKey("state"))       user.setState(body.get("state"));
        if (body.containsKey("city"))        user.setCity(body.get("city"));

        userRepository.save(user);
        user.setPassword(null);
        return ResponseEntity.ok(ApiResponse.success("Profile updated", user));
    }
}
