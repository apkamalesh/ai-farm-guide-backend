package com.aifarmguide.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {
    private Long id;
    private String farmerName;
    private String state;
    private String city;
    private String category;
    private String productName;
    private String farmerPhone;
    private Double price;
    private Integer quantity;
    private LocalDateTime createdAt;
}
