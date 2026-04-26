package com.aifarmguide.service;

import com.aifarmguide.dto.NewsResponse;
import com.aifarmguide.model.News;
import com.aifarmguide.repository.NewsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NewsService {

    @Autowired
    private NewsRepository newsRepository;

    public List<NewsResponse> getLatestNews(String language) {
        return newsRepository.findTop10ByLanguageOrderByPublishedAtDesc(language)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<NewsResponse> getNewsByCategory(String category, String language) {
        return newsRepository.findByCategoryAndLanguageOrderByPublishedAtDesc(category, language)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<NewsResponse> getAllNews(String language) {
        return newsRepository.findByLanguageOrderByPublishedAtDesc(language)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public NewsResponse getNewsById(Long id) {
        News news = newsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("News not found"));
        return toResponse(news);
    }

    private NewsResponse toResponse(News n) {
        return NewsResponse.builder()
                .id(n.getId())
                .title(n.getTitle())
                .content(n.getContent())
                .category(n.getCategory())
                .imageUrl(n.getImageUrl())
                .publishedAt(n.getPublishedAt())
                .language(n.getLanguage())
                .build();
    }
}
