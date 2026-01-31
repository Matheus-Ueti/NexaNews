package com.example.NexaNews.model;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Modelo que representa uma notícia
 * Será armazenado no Firebase Firestore
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class News {
    
    private String id;
    private String title;
    private String description;
    private String content;
    private String imageUrl;
    private String sourceUrl;
    private String sourceName;
    
    private LocalDateTime publishedAt;
    
    // Categorias: Geopolítica, China, Mercados, etc
    private List<String> categories;
    
    // Resumos gerados pela IA
    private String shortSummary;
    private String technicalSummary;
    private String executiveSummary;
    
    // Sentimento: POSITIVE, NEGATIVE, NEUTRAL
    private String sentiment;
    
    // Palavras-chave extraídas
    private List<String> keywords;
    
    // Criptomoedas mencionadas
    private List<String> cryptoMentions;
}
