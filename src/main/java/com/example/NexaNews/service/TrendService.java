package com.example.NexaNews.service;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.NexaNews.model.Trend;

/**
 * Service para gerenciar tendências
 * Por enquanto com dados MOCKADOS
 */
@Service
public class TrendService {
    
    // Dados mockados de tendências
    private final List<Trend> mockTrends = Arrays.asList(
            Trend.builder()
                    .id("1")
                    .keyword("Inteligência Artificial")
                    .newsCount(145)
                    .growthPercentage(12.0)
                    .date(LocalDate.now())
                    .build(),
            
            Trend.builder()
                    .id("2")
                    .keyword("Economia Global")
                    .newsCount(98)
                    .growthPercentage(8.0)
                    .date(LocalDate.now())
                    .build(),
            
            Trend.builder()
                    .id("3")
                    .keyword("Sustentabilidade")
                    .newsCount(87)
                    .growthPercentage(-3.0)
                    .date(LocalDate.now())
                    .build(),
            
            Trend.builder()
                    .id("4")
                    .keyword("Tecnologia 5G")
                    .newsCount(76)
                    .growthPercentage(15.0)
                    .date(LocalDate.now())
                    .build(),
            
            Trend.builder()
                    .id("5")
                    .keyword("Criptomoedas")
                    .newsCount(64)
                    .growthPercentage(22.0)
                    .date(LocalDate.now())
                    .build()
    );
    
    /**
     * Retorna todas as tendências do dia
     */
    public List<Trend> getTodayTrends() {
        return mockTrends;
    }
}
