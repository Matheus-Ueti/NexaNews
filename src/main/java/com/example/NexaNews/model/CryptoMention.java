package com.example.NexaNews.model;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Modelo que representa menções de criptomoedas
 * Ranking das criptos mais mencionadas do dia
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CryptoMention {
    
    private String id;
    private String cryptoName;
    private String symbol;
    private int mentionCount;
    private String sentiment;
    private LocalDate date;
}
