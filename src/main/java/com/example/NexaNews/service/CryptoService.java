package com.example.NexaNews.service;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.NexaNews.model.CryptoMention;

/**
 * Service para gerenciar criptomoedas mencionadas
 * Por enquanto com dados MOCKADOS
 */
@Service
public class CryptoService {
    
    // Dados mockados de criptomoedas
    private final List<CryptoMention> mockCryptos = Arrays.asList(
            CryptoMention.builder()
                    .id("1")
                    .cryptoName("Bitcoin")
                    .symbol("BTC")
                    .mentionCount(142)
                    .sentiment("POSITIVE")
                    .date(LocalDate.now())
                    .build(),
            
            CryptoMention.builder()
                    .id("2")
                    .cryptoName("Ethereum")
                    .symbol("ETH")
                    .mentionCount(98)
                    .sentiment("POSITIVE")
                    .date(LocalDate.now())
                    .build(),
            
            CryptoMention.builder()
                    .id("3")
                    .cryptoName("Ripple")
                    .symbol("XRP")
                    .mentionCount(67)
                    .sentiment("NEUTRAL")
                    .date(LocalDate.now())
                    .build(),
            
            CryptoMention.builder()
                    .id("4")
                    .cryptoName("Cardano")
                    .symbol("ADA")
                    .mentionCount(54)
                    .sentiment("POSITIVE")
                    .date(LocalDate.now())
                    .build(),
            
            CryptoMention.builder()
                    .id("5")
                    .cryptoName("Solana")
                    .symbol("SOL")
                    .mentionCount(43)
                    .sentiment("NEGATIVE")
                    .date(LocalDate.now())
                    .build()
    );
    
    /**
     * Retorna ranking de criptomoedas do dia
     */
    public List<CryptoMention> getTodayCryptos() {
        return mockCryptos;
    }
}
