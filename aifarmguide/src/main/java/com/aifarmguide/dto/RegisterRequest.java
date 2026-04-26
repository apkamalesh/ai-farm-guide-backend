package com.aifarmguide.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class RegisterRequest {
    @NotBlank private String username;
    @NotBlank @Size(min = 6) private String password;
    @Email @NotBlank private String email;
    private String fullName;
    private String phoneNumber;
    private String state;
    private String city;
    private String preferredLanguage = "en";
}
