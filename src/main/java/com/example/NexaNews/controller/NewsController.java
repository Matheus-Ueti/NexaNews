package com.example.NexaNews.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.NexaNews.dto.NewsDTO;
import com.example.NexaNews.dto.NewsDetailDTO;
import com.example.NexaNews.service.NewsService;

/**
 * Controller para endpoints de notícias
 * ROTAS PÚBLICAS - não precisam de autenticação
 */
@RestController
@RequestMapping("/api/news")
@CrossOrigin(origins = "*")
public class NewsController {
    
    private final NewsService newsService;
    
    public NewsController(NewsService newsService) {
        this.newsService = newsService;
    }
    
    /**
     * GET /api/news
     * Retorna todas as notícias
     */
    @GetMapping
    public ResponseEntity<List<NewsDTO>> getAllNews() {
        List<NewsDTO> news = newsService.getAllNews();
        return ResponseEntity.ok(news);
    }
    
    /**
     * GET /api/news/{id}
     * Retorna detalhes de uma notícia específica
     */
    @GetMapping("/{id}")
    public ResponseEntity<NewsDetailDTO> getNewsById(@PathVariable String id) {
        return newsService.getNewsById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * GET /api/news/category/{category}
     * Retorna notícias filtradas por categoria
     * Exemplos: Geopolítica, China, Mercados, Bitcoin, etc
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<NewsDTO>> getNewsByCategory(@PathVariable String category) {
        List<NewsDTO> news = newsService.getNewsByCategory(category);
        return ResponseEntity.ok(news);
    }
    
    /**
     * GET /api/news/sentiment/{sentiment}
     * Retorna notícias filtradas por sentimento
     * Valores: POSITIVE, NEGATIVE, NEUTRAL
     */
    @GetMapping("/sentiment/{sentiment}")
    public ResponseEntity<List<NewsDTO>> getNewsBySentiment(@PathVariable String sentiment) {
        List<NewsDTO> news = newsService.getNewsBySentiment(sentiment);
        return ResponseEntity.ok(news);
    }
}
