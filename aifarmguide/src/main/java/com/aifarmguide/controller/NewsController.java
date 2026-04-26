package com.aifarmguide.controller;

import com.aifarmguide.dto.*;
import com.aifarmguide.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/news")
public class NewsController {

    @Autowired
    private NewsService newsService;

    // GET /api/news?lang=en
    @GetMapping
    public ResponseEntity<ApiResponse<List<NewsResponse>>> getNews(
            @RequestParam(defaultValue = "en") String lang) {
        return ResponseEntity.ok(ApiResponse.success(newsService.getLatestNews(lang)));
    }

    // GET /api/news/all?lang=en
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<NewsResponse>>> getAllNews(
            @RequestParam(defaultValue = "en") String lang) {
        return ResponseEntity.ok(ApiResponse.success(newsService.getAllNews(lang)));
    }

    // GET /api/news/category/{category}?lang=en
    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<List<NewsResponse>>> getNewsByCategory(
            @PathVariable String category,
            @RequestParam(defaultValue = "en") String lang) {
        return ResponseEntity.ok(ApiResponse.success(newsService.getNewsByCategory(category, lang)));
    }

    // GET /api/news/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<NewsResponse>> getNewsById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(newsService.getNewsById(id)));
    }
}
