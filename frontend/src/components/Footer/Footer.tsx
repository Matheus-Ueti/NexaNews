import React from 'react';
import './Footer.css';

/**
 * Componente Footer - Rodapé da aplicação
 */
const Footer: React.FC = () => {
  return (
    <footer className="footer">
      <div className="footer-container">
        <div className="footer-section">
          <h3>NOTÍCIAS</h3>
          <ul>
            <li>Todas</li>
            <li>Geopolítica</li>
            <li>China</li>
            <li>Mercados</li>
            <li>União Europeia</li>
            <li>Tecnologia</li>
            <li>Energia</li>
            <li>Bitcoin</li>
          </ul>
        </div>
        
        <div className="footer-section">
          <h3>RECURSOS</h3>
          <ul>
            <li>Chat IA Contextual</li>
            <li>Análises com IA</li>
            <li>Resumos Automáticos</li>
            <li>Tendências</li>
            <li>Principais Tópicos</li>
          </ul>
        </div>
        
        <div className="footer-section">
          <h3>SOBRE</h3>
          <ul>
            <li>Sobre o NexaNews</li>
            <li>Como Funciona a IA</li>
            <li>Fontes de Notícias</li>
            <li>Contato</li>
            <li>Ajuda</li>
          </ul>
        </div>
        
        <div className="footer-section">
          <h3>CONTA</h3>
          <ul>
            <li>Entrar</li>
            <li>Criar Conta</li>
            <li>Gerenciar Conta</li>
          </ul>
        </div>
      </div>
      
      <div className="footer-bottom">
        <p>© 2026 NexaNews</p>
        <div className="footer-links">
          <span>Termos de Serviço</span>
          <span>Política de Privacidade</span>
          <span>Cookies</span>
          <span>Acessibilidade</span>
        </div>
      </div>
      
      <div className="footer-disclaimer">
        <p>
          NexaNews utiliza inteligência artificial para análise de notícias geopolíticas.
          As análises são geradas automaticamente e devem ser utilizadas apenas para fins informativos.
        </p>
      </div>
    </footer>
  );
};

export default Footer;
