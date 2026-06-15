export interface Company {
  id: number;
  name: string;
  slug: string;
  isPublic: boolean;
  ticker: string | null;
  exchange: string | null;
  country: string | null;
  sector: string | null;
  description: string | null;
  website: string | null;
}

export interface Brand {
  id: number;
  name: string;
  slug: string;
  category: string | null;
  description: string | null;
  aliases: string[];
}

export interface Ownership {
  relationship: string;
  notes: string | null;
  company: Company;
}

export interface WrongCompany {
  name: string;
  ticker: string | null;
  exchange: string | null;
}

export interface Confusion {
  reason: string;
  wrongCompany: WrongCompany | null;
  brandName?: string;
  wrongCompanyName?: string;
}

export interface SearchResult {
  type: 'brand' | 'company';
  id: number;
  slug: string;
  name: string;
  category?: string;
  ownerName?: string;
  isPublic: boolean;
  ticker?: string | null;
  exchange?: string | null;
  sector?: string;
}

export interface SearchResponse {
  results: SearchResult[];
  query: string;
}

export interface GraphNode {
  id: string;
  label: string;
  nodeType: 'brand' | 'company' | 'wrong-company';
  isPublic: boolean;
  ticker?: string | null;
  slug?: string;
}

export interface GraphEdge {
  id: string;
  source: string;
  target: string;
  label: string;
}

export interface OwnershipGraph {
  nodes: GraphNode[];
  edges: GraphEdge[];
}

export interface BrandDetail {
  type: 'brand';
  brand: Brand;
  owners: Ownership[];
  investableCompany: Company | null;
  investmentAvailable: boolean;
  confusions: Confusion[];
  graph: OwnershipGraph;
}

export interface BrandSummary extends Brand {
  relationship: string;
  notes: string | null;
}

export interface CompanyDetail {
  type: 'company';
  company: Company;
  brands: BrandSummary[];
  investmentAvailable: boolean;
  confusions: Confusion[];
}

export interface Stats {
  brands: number;
  companies: number;
  publicCompanies: number;
  privateCompanies: number;
}

export interface AuthResponse {
  token: string;
  email: string;
  fullName: string;
}

export interface LoginRequest {
  email: string;
  password: string;
}

export interface RegisterRequest {
  fullName: string;
  email: string;
  password: string;
}
