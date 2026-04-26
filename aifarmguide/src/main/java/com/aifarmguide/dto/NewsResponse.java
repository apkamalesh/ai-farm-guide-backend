package com.aifarmguide.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewsResponse {
    private Long id;
    private String title;
    private String content;
    private String category;
    private String imageUrl;
    private LocalDateTime publishedAt;
    private String language;
}
