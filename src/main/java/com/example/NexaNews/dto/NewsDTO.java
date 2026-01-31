package com.example.NexaNews.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para retornar notícias básicas (lista)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewsDTO {
    
    private String id;
    private String title;
    private String description;
    private String imageUrl;
    private String sourceUrl;
    private String sourceName;
    private LocalDateTime publishedAt;
    
    private String shortSummary;
    private String sentiment;
    private List<String> categories;
    private List<String> keywords;
}
