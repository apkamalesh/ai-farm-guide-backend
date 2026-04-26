package com.aifarmguide.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "market_prices")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MarketPrice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String category; // Vegetables, Fruits, Flowers

    @Column(name = "product_name", nullable = false)
    private String productName;

    @Column(nullable = false)
    private Double price; // price per kg in INR

    @Column(name = "change_percent")
    private Double changePercent; // positive = up, negative = down

    @Column(name = "price_date", nullable = false)
    private LocalDate priceDate;

    @Column
    private String unit = "kg";
}
