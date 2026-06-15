import { Routes, Route } from 'react-router-dom';
import Layout from './components/Layout';
import HomePage from './pages/HomePage';
import BrandPage from './pages/BrandPage';
import CompanyPage from './pages/CompanyPage';
import LoginPage from './pages/LoginPage';

export default function App() {
  return (
    <Layout>
      <Routes>
        <Route path="/" element={<HomePage />} />
        <Route path="/brand/:slug" element={<BrandPage />} />
        <Route path="/company/:slug" element={<CompanyPage />} />
        <Route path="/login" element={<LoginPage />} />
      </Routes>
    </Layout>
  );
}
