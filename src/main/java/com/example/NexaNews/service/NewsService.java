package com.example.NexaNews.service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.NexaNews.dto.NewsDTO;
import com.example.NexaNews.dto.NewsDetailDTO;
import com.example.NexaNews.model.News;

/**
 * Service para gerenciar notícias
 * Por enquanto com dados MOCKADOS
 */
@Service
public class NewsService {
    
    // Dados mockados de notícias
    private final List<News> mockNews = Arrays.asList(
            News.builder()
                    .id("1")
                    .title("China anuncia nova política econômica para 2026")
                    .description("Governo chinês implementa medidas para estimular crescimento econômico")
                    .content("Pequim anunciou hoje um pacote abrangente de medidas econômicas...")
                    .imageUrl("https://images.unsplash.com/photo-1526304640581-d334cdbbf45e?w=800")
                    .sourceUrl("https://exemplo.com/noticia1")
                    .sourceName("Reuters")
                    .publishedAt(LocalDateTime.now().minusHours(2))
                    .categories(Arrays.asList("China", "Geopolítica", "Mercados"))
                    .shortSummary("China anuncia pacote econômico para estimular crescimento")
                    .technicalSummary("Análise técnica detalhada das medidas econômicas chinesas...")
                    .executiveSummary("Resumo executivo para tomadores de decisão...")
                    .sentiment("POSITIVE")
                    .keywords(Arrays.asList("China", "Economia", "Crescimento"))
                    .cryptoMentions(Arrays.asList("Bitcoin", "Ethereum"))
                    .build(),
            
            News.builder()
                    .id("2")
                    .title("Bitcoin atinge novo recorde histórico")
                    .description("Criptomoeda supera marca de $150.000 pela primeira vez")
                    .content("O Bitcoin atingiu hoje um novo recorde histórico...")
                    .imageUrl("https://images.unsplash.com/photo-1518546305927-5a555bb7020d?w=800")
                    .sourceUrl("https://exemplo.com/noticia2")
                    .sourceName("CoinDesk")
                    .publishedAt(LocalDateTime.now().minusHours(5))
                    .categories(Arrays.asList("Bitcoin", "Tecnologia"))
                    .shortSummary("Bitcoin supera $150.000 em novo recorde histórico")
                    .technicalSummary("Análise técnica do movimento de preço do Bitcoin...")
                    .executiveSummary("Impactos do novo recorde do Bitcoin no mercado...")
                    .sentiment("POSITIVE")
                    .keywords(Arrays.asList("Bitcoin", "Recorde", "Criptomoeda"))
                    .cryptoMentions(Arrays.asList("Bitcoin"))
                    .build(),
            
            News.builder()
                    .id("3")
                    .title("União Europeia aprova nova regulação de IA")
                    .description("Parlamento europeu vota regulamentação mais rígida para inteligência artificial")
                    .content("O Parlamento Europeu aprovou hoje novas regras para IA...")
                    .imageUrl("https://images.unsplash.com/photo-1451187580459-43490279c0fa?w=800")
                    .sourceUrl("https://exemplo.com/noticia3")
                    .sourceName("BBC News")
                    .publishedAt(LocalDateTime.now().minusHours(8))
                    .categories(Arrays.asList("União Europeia", "Tecnologia", "Geopolítica"))
                    .shortSummary("UE aprova regulação mais rígida para inteligência artificial")
                    .technicalSummary("Detalhes técnicos da nova regulação europeia de IA...")
                    .executiveSummary("Impactos da regulação de IA nas empresas de tecnologia...")
                    .sentiment("NEUTRAL")
                    .keywords(Arrays.asList("União Europeia", "IA", "Regulação"))
                    .cryptoMentions(Arrays.asList())
                    .build(),
            
            News.builder()
                    .id("4")
                    .title("Tensões geopolíticas afetam mercado de energia")
                    .description("Preço do petróleo sobe 5% após anúncio de cortes de produção")
                    .content("Os preços do petróleo subiram significativamente hoje...")
                    .imageUrl("https://images.unsplash.com/photo-1473341304170-971dccb5ac1e?w=800")
                    .sourceUrl("https://exemplo.com/noticia4")
                    .sourceName("Bloomberg")
                    .publishedAt(LocalDateTime.now().minusHours(12))
                    .categories(Arrays.asList("Energia", "Mercados", "Geopolítica"))
                    .shortSummary("Petróleo sobe 5% com cortes de produção anunciados")
                    .technicalSummary("Análise técnica do mercado de petróleo e energia...")
                    .executiveSummary("Impactos dos cortes de produção no mercado global...")
                    .sentiment("NEGATIVE")
                    .keywords(Arrays.asList("Petróleo", "Energia", "OPEC"))
                    .cryptoMentions(Arrays.asList())
                    .build(),
            
            News.builder()
                    .id("5")
                    .title("Ethereum completa grande atualização de rede")
                    .description("Nova versão traz melhorias de escalabilidade e eficiência")
                    .content("A rede Ethereum concluiu hoje sua mais recente atualização...")
                    .imageUrl("https://images.unsplash.com/photo-1622630998477-20aa696ecb05?w=800")
                    .sourceUrl("https://exemplo.com/noticia5")
                    .sourceName("CoinTelegraph")
                    .publishedAt(LocalDateTime.now().minusHours(15))
                    .categories(Arrays.asList("Tecnologia", "Bitcoin"))
                    .shortSummary("Ethereum implementa atualização para maior escalabilidade")
                    .technicalSummary("Detalhes técnicos da atualização do Ethereum...")
                    .executiveSummary("Implicações da atualização para o ecossistema crypto...")
                    .sentiment("POSITIVE")
                    .keywords(Arrays.asList("Ethereum", "Blockchain", "Atualização"))
                    .cryptoMentions(Arrays.asList("Ethereum", "Bitcoin"))
                    .build()
    );
    
    /**
     * Retorna todas as notícias
     */
    public List<NewsDTO> getAllNews() {
        return mockNews.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Retorna notícias por categoria
     */
    public List<NewsDTO> getNewsByCategory(String category) {
        return mockNews.stream()
                .filter(news -> news.getCategories().contains(category))
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Retorna notícias por sentimento
     */
    public List<NewsDTO> getNewsBySentiment(String sentiment) {
        return mockNews.stream()
                .filter(news -> news.getSentiment().equalsIgnoreCase(sentiment))
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Retorna detalhes completos de uma notícia pelo ID
     */
    public Optional<NewsDetailDTO> getNewsById(String id) {
        return mockNews.stream()
                .filter(news -> news.getId().equals(id))
                .map(this::convertToDetailDTO)
                .findFirst();
    }
    
    /**
     * Converte News para NewsDTO (resumido)
     */
    private NewsDTO convertToDTO(News news) {
        return NewsDTO.builder()
                .id(news.getId())
                .title(news.getTitle())
                .description(news.getDescription())
                .imageUrl(news.getImageUrl())
                .sourceUrl(news.getSourceUrl())
                .sourceName(news.getSourceName())
                .publishedAt(news.getPublishedAt())
                .shortSummary(news.getShortSummary())
                .sentiment(news.getSentiment())
                .categories(news.getCategories())
                .keywords(news.getKeywords())
                .build();
    }
    
    /**
     * Converte News para NewsDetailDTO (completo)
     */
    private NewsDetailDTO convertToDetailDTO(News news) {
        return NewsDetailDTO.builder()
                .id(news.getId())
                .title(news.getTitle())
                .description(news.getDescription())
                .content(news.getContent())
                .imageUrl(news.getImageUrl())
                .sourceUrl(news.getSourceUrl())
                .sourceName(news.getSourceName())
                .publishedAt(news.getPublishedAt())
                .shortSummary(news.getShortSummary())
                .technicalSummary(news.getTechnicalSummary())
                .executiveSummary(news.getExecutiveSummary())
                .sentiment(news.getSentiment())
                .categories(news.getCategories())
                .keywords(news.getKeywords())
                .cryptoMentions(news.getCryptoMentions())
                .build();
    }
}
