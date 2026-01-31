package com.example.NexaNews.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para retornar detalhes completos de uma notícia
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewsDetailDTO {
    
    private String id;
    private String title;
    private String description;
    private String content;
    private String imageUrl;
    private String sourceUrl;
    private String sourceName;
    private LocalDateTime publishedAt;
    
    private String shortSummary;
    private String technicalSummary;
    private String executiveSummary;
    private String sentiment;
    
    private List<String> categories;
    private List<String> keywords;
    private List<String> cryptoMentions;
}
