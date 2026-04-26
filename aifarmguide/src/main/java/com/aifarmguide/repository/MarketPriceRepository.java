package com.aifarmguide.repository;

import com.aifarmguide.model.MarketPrice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface MarketPriceRepository extends JpaRepository<MarketPrice, Long> {

    List<MarketPrice> findByCategory(String category);

    List<MarketPrice> findByPriceDate(LocalDate date);

    @Query("SELECT m FROM MarketPrice m WHERE m.priceDate = (SELECT MAX(m2.priceDate) FROM MarketPrice m2)")
    List<MarketPrice> findLatestPrices();

    @Query("SELECT m FROM MarketPrice m WHERE m.category = :category AND m.priceDate = (SELECT MAX(m2.priceDate) FROM MarketPrice m2 WHERE m2.category = :category)")
    List<MarketPrice> findLatestByCategory(String category);
}
