import axios, { AxiosResponse } from 'axios';

/**
 * Tipos dos dados
 */
export interface NewsDTO {
  id: string;
  title: string;
  description: string;
  imageUrl: string;
  sourceUrl: string;
  sourceName: string;
  publishedAt: string;
  shortSummary: string;
  sentiment: string;
  categories: string[];
  keywords: string[];
}

export interface NewsDetailDTO extends NewsDTO {
  content: string;
  technicalSummary: string;
  executiveSummary: string;
  cryptoMentions: string[];
}

export interface Trend {
  id: string;
  keyword: string;
  newsCount: number;
  growthPercentage: number;
  date: string;
}

export interface CryptoMention {
  id: string;
  cryptoName: string;
  symbol: string;
  mentionCount: number;
  sentiment: string;
  date: string;
}

export interface ChatRequest {
  newsId: string;
  question: string;
}

export interface ChatResponse {
  answer: string;
}

/**
 * Cliente axios configurado para as APIs do backend
 */
const api = axios.create({
  baseURL: 'http://localhost:8080/api',
  headers: {
    'Content-Type': 'application/json'
  }
});

/**
 * Serviços da API
 */
export const newsService = {
  getAllNews: (): Promise<AxiosResponse<NewsDTO[]>> => 
    api.get<NewsDTO[]>('/news'),
  
  getNewsById: (id: string): Promise<AxiosResponse<NewsDetailDTO>> => 
    api.get<NewsDetailDTO>(`/news/${id}`),
  
  getNewsByCategory: (category: string): Promise<AxiosResponse<NewsDTO[]>> => 
    api.get<NewsDTO[]>(`/news/category/${category}`),
  
  getNewsBySentiment: (sentiment: string): Promise<AxiosResponse<NewsDTO[]>> => 
    api.get<NewsDTO[]>(`/news/sentiment/${sentiment}`)
};

export const trendService = {
  getTodayTrends: (): Promise<AxiosResponse<Trend[]>> => 
    api.get<Trend[]>('/trends')
};

export const cryptoService = {
  getTodayCryptos: (): Promise<AxiosResponse<CryptoMention[]>> => 
    api.get<CryptoMention[]>('/crypto')
};

export const chatService = {
  askQuestion: (newsId: string, question: string): Promise<AxiosResponse<ChatResponse>> => 
    api.post<ChatResponse>('/chat', { newsId, question })
};

export default api;
