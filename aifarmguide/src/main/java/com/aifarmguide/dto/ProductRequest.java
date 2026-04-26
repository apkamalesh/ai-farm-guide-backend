package com.aifarmguide.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class ProductRequest {
    @NotBlank private String farmerName;
    @NotBlank private String state;
    @NotBlank private String city;
    @NotBlank private String category;
    @NotBlank private String productName;
    @NotBlank private String farmerPhone;
    @NotNull @Positive private Double price;
    @NotNull @Positive private Integer quantity;
}
