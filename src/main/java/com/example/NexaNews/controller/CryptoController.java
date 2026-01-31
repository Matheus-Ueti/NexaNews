package com.example.NexaNews.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.NexaNews.model.CryptoMention;
import com.example.NexaNews.service.CryptoService;

/**
 * Controller para endpoints de criptomoedas
 * ROTAS PÚBLICAS - não precisam de autenticação
 */
@RestController
@RequestMapping("/api/crypto")
@CrossOrigin(origins = "*")
public class CryptoController {
    
    private final CryptoService cryptoService;
    
    public CryptoController(CryptoService cryptoService) {
        this.cryptoService = cryptoService;
    }
    
    /**
     * GET /api/crypto
     * Retorna ranking de criptomoedas mais mencionadas do dia
     */
    @GetMapping
    public ResponseEntity<List<CryptoMention>> getTodayCryptos() {
        List<CryptoMention> cryptos = cryptoService.getTodayCryptos();
        return ResponseEntity.ok(cryptos);
    }
}
