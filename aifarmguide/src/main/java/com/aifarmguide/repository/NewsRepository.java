package com.aifarmguide.repository;

import com.aifarmguide.model.News;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NewsRepository extends JpaRepository<News, Long> {
    List<News> findByLanguageOrderByPublishedAtDesc(String language);
    List<News> findByCategoryAndLanguageOrderByPublishedAtDesc(String category, String language);
    List<News> findTop10ByLanguageOrderByPublishedAtDesc(String language);
}
