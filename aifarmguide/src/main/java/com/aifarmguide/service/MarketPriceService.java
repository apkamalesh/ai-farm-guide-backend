package com.aifarmguide.service;

import com.aifarmguide.dto.MarketPriceResponse;
import com.aifarmguide.model.MarketPrice;
import com.aifarmguide.repository.MarketPriceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class MarketPriceService {

    @Autowired
    private MarketPriceRepository marketPriceRepository;

    public List<MarketPriceResponse> getLatestPrices() {
        return marketPriceRepository.findLatestPrices()
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public Map<String, List<MarketPriceResponse>> getLatestPricesGrouped() {
        return marketPriceRepository.findLatestPrices()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.groupingBy(MarketPriceResponse::getCategory));
    }

    public List<MarketPriceResponse> getPricesByCategory(String category) {
        return marketPriceRepository.findLatestByCategory(category)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<MarketPriceResponse> getAllPrices() {
        return marketPriceRepository.findAll()
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    // Admin method to add/update prices
    public MarketPriceResponse savePrice(MarketPrice price) {
        return toResponse(marketPriceRepository.save(price));
    }

    private MarketPriceResponse toResponse(MarketPrice m) {
        return MarketPriceResponse.builder()
                .id(m.getId())
                .category(m.getCategory())
                .productName(m.getProductName())
                .price(m.getPrice())
                .changePercent(m.getChangePercent())
                .unit(m.getUnit())
                .priceDate(m.getPriceDate())
                .build();
    }
}
