package com.example.NexaNews.model;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Modelo que representa uma tendência
 * Palavras-chave emergentes com volume de menções
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Trend {
    
    private String id;
    private String keyword;
    private int newsCount;
    private double growthPercentage;
    private LocalDate date;
}
