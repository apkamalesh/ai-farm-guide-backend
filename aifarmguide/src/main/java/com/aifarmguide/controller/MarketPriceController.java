package com.aifarmguide.controller;

import com.aifarmguide.dto.*;
import com.aifarmguide.service.MarketPriceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/market-prices")
public class MarketPriceController {

    @Autowired
    private MarketPriceService marketPriceService;

    // GET /api/market-prices — all latest prices
    @GetMapping
    public ResponseEntity<ApiResponse<List<MarketPriceResponse>>> getLatestPrices() {
        return ResponseEntity.ok(ApiResponse.success(marketPriceService.getLatestPrices()));
    }

    // GET /api/market-prices/grouped — grouped by category (Vegetables, Fruits, Flowers)
    @GetMapping("/grouped")
    public ResponseEntity<ApiResponse<Map<String, List<MarketPriceResponse>>>> getGroupedPrices() {
        return ResponseEntity.ok(ApiResponse.success(marketPriceService.getLatestPricesGrouped()));
    }

    // GET /api/market-prices/category/{category}
    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<List<MarketPriceResponse>>> getPricesByCategory(
            @PathVariable String category) {
        return ResponseEntity.ok(ApiResponse.success(marketPriceService.getPricesByCategory(category)));
    }

    // GET /api/market-prices/all
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<MarketPriceResponse>>> getAllPrices() {
        return ResponseEntity.ok(ApiResponse.success(marketPriceService.getAllPrices()));
    }
}
