import { apiClient } from './client';
import type {
  BrandDetail,
  CompanyDetail,
  SearchResponse,
  Stats,
} from '@/types';

export async function search(query: string): Promise<SearchResponse> {
  const { data } = await apiClient.get<SearchResponse>('/search', { params: { q: query } });
  return data;
}

export async function getBrand(slug: string): Promise<BrandDetail> {
  const { data } = await apiClient.get<BrandDetail>(`/brands/${slug}`);
  return data;
}

export async function getCompany(slug: string): Promise<CompanyDetail> {
  const { data } = await apiClient.get<CompanyDetail>(`/companies/${slug}`);
  return data;
}

export async function getFeatured(): Promise<{ featured: BrandDetail[] }> {
  const { data } = await apiClient.get<{ featured: BrandDetail[] }>('/featured');
  return data;
}

export async function getStats(): Promise<Stats> {
  const { data } = await apiClient.get<Stats>('/stats');
  return data;
}
