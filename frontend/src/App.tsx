import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import Header from './components/Header/Header';
import Footer from './components/Footer/Footer';
import './App.css';

/**
 * Componente principal da aplicação
 */
const App: React.FC = () => {
  return (
    <Router>
      <div className="App">
        <Header />
        <main className="main-content">
          <Routes>
            <Route path="/" element={<div>Home Page (em construção)</div>} />
            <Route path="/news/:id" element={<div>News Detail (em construção)</div>} />
            <Route path="/auth" element={<div>Auth Page (em construção)</div>} />
          </Routes>
        </main>
        <Footer />
      </div>
    </Router>
  );
};

export default App;
