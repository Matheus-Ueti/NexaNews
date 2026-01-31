package com.example.NexaNews.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.NexaNews.model.Trend;
import com.example.NexaNews.service.TrendService;

/**
 * Controller para endpoints de tendências
 * ROTAS PÚBLICAS - não precisam de autenticação
 */
@RestController
@RequestMapping("/api/trends")
@CrossOrigin(origins = "*")
public class TrendController {
    
    private final TrendService trendService;
    
    public TrendController(TrendService trendService) {
        this.trendService = trendService;
    }
    
    /**
     * GET /api/trends
     * Retorna as principais tendências do dia
     */
    @GetMapping
    public ResponseEntity<List<Trend>> getTodayTrends() {
        List<Trend> trends = trendService.getTodayTrends();
        return ResponseEntity.ok(trends);
    }
}
