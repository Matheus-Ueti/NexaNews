import React from 'react';
import { Link } from 'react-router-dom';
import './Header.css';

/**
 * Componente Header - Cabeçalho da aplicação
 */
const Header: React.FC = () => {
  return (
    <header className="header">
      <div className="header-container">
        <Link to="/" className="logo">
          <h1>NexaNews</h1>
          <span className="subtitle">Análise Geopolítica e Mercados Globais com IA</span>
        </Link>
        
        <nav className="nav">
          <Link to="/auth" className="btn-login">
            Entrar
          </Link>
        </nav>
      </div>
    </header>
  );
};

export default Header;
