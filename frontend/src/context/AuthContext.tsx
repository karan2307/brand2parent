import { createContext, useContext, useMemo, useState, type ReactNode } from 'react';
import { getAuthToken, setAuthToken } from '@/api/client';
import { login as apiLogin, logout as apiLogout, register as apiRegister } from '@/api/auth';
import type { AuthResponse, LoginRequest, RegisterRequest } from '@/types';

interface AuthContextValue {
  user: AuthResponse | null;
  isAuthenticated: boolean;
  login: (request: LoginRequest) => Promise<void>;
  register: (request: RegisterRequest) => Promise<void>;
  logout: () => void;
}

const AuthContext = createContext<AuthContextValue | null>(null);

const USER_KEY = 'b2p_user';

function loadUser(): AuthResponse | null {
  const raw = localStorage.getItem(USER_KEY);
  if (!raw || !getAuthToken()) return null;
  try {
    return JSON.parse(raw) as AuthResponse;
  } catch {
    return null;
  }
}

export function AuthProvider({ children }: { children: ReactNode }) {
  const [user, setUser] = useState<AuthResponse | null>(loadUser);

  const value = useMemo<AuthContextValue>(() => ({
    user,
    isAuthenticated: !!user,
    async login(request) {
      const response = await apiLogin(request);
      localStorage.setItem(USER_KEY, JSON.stringify(response));
      setUser(response);
    },
    async register(request) {
      const response = await apiRegister(request);
      localStorage.setItem(USER_KEY, JSON.stringify(response));
      setUser(response);
    },
    logout() {
      apiLogout();
      localStorage.removeItem(USER_KEY);
      setAuthToken(null);
      setUser(null);
    },
  }), [user]);

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  const ctx = useContext(AuthContext);
  if (!ctx) throw new Error('useAuth must be used within AuthProvider');
  return ctx;
}
