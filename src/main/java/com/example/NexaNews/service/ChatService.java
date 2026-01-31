package com.example.NexaNews.service;

import org.springframework.stereotype.Service;

import com.example.NexaNews.dto.ChatResponse;

/**
 * Service para chat com IA (Groq)
 * Por enquanto com respostas MOCKADAS
 */
@Service
public class ChatService {
    
    /**
     * Processa pergunta do usuário sobre uma notícia
     * Por enquanto retorna respostas mockadas
     */
    public ChatResponse askQuestion(String newsId, String question) {
        
        // Resposta mockada baseada em algumas palavras-chave
        String answer;
        
        if (question.toLowerCase().contains("bitcoin") || question.toLowerCase().contains("cripto")) {
            answer = "O Bitcoin tem sido impactado positivamente por políticas econômicas expansionistas " +
                    "e maior adoção institucional. O recorde histórico reflete a confiança crescente no ativo " +
                    "como reserva de valor e hedge contra inflação.";
        } else if (question.toLowerCase().contains("china")) {
            answer = "As políticas econômicas da China visam estimular o crescimento doméstico através de " +
                    "investimentos em infraestrutura e tecnologia. Isso pode ter impactos significativos nos " +
                    "mercados globais e nas cadeias de suprimento.";
        } else if (question.toLowerCase().contains("união europeia") || question.toLowerCase().contains("europa")) {
            answer = "A União Europeia está liderando a regulamentação de tecnologias emergentes como IA, " +
                    "estabelecendo padrões que podem influenciar regulações globais. Empresas precisam se " +
                    "adaptar a essas novas diretrizes.";
        } else if (question.toLowerCase().contains("como") && question.toLowerCase().contains("criança")) {
            answer = "Imagine que o mercado é como um grande jogo de troca-troca. Quando muitas pessoas " +
                    "querem comprar algo (como Bitcoin), o preço sobe. É como quando um brinquedo fica " +
                    "muito popular e todo mundo quer ter!";
        } else {
            answer = "Com base na análise da notícia, podemos observar que esse evento tem implicações " +
                    "significativas para os mercados globais. Os investidores devem monitorar desenvolvimentos " +
                    "futuros e considerar os riscos e oportunidades apresentados.";
        }
        
        return ChatResponse.builder()
                .answer(answer)
                .build();
    }
}
