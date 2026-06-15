import { apiClient, setAuthToken } from './client';
import type { AuthResponse, LoginRequest, RegisterRequest } from '@/types';

export async function login(request: LoginRequest): Promise<AuthResponse> {
  const { data } = await apiClient.post<AuthResponse>('/auth/login', request);
  setAuthToken(data.token);
  return data;
}

export async function register(request: RegisterRequest): Promise<AuthResponse> {
  const { data } = await apiClient.post<AuthResponse>('/auth/register', request);
  setAuthToken(data.token);
  return data;
}

export function logout() {
  setAuthToken(null);
}
