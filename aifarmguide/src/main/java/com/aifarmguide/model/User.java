package com.aifarmguide.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "full_name")
    private String fullName;

    @Column(nullable = false)
    private String role; // FARMER, ADMIN

    @Column(name = "preferred_language")
    private String preferredLanguage = "en"; // en or ta (Tamil)

    @Column(name = "phone_number")
    private String phoneNumber;

    private String state;
    private String city;
}
