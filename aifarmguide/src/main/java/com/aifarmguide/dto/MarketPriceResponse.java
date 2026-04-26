package com.aifarmguide.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MarketPriceResponse {
    private Long id;
    private String category;
    private String productName;
    private Double price;
    private Double changePercent;
    private String unit;
    private LocalDate priceDate;
}
