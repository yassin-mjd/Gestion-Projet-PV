import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { AuthResponse } from './models';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private http = inject(HttpClient);

  login(login: string, password: string) {
    return this.http.post<AuthResponse>('/api/auth/login', { login, password });
  }

  setSession(a: AuthResponse) {
    localStorage.setItem('token', a.token);
    localStorage.setItem('role', a.role);
    localStorage.setItem('nom', a.nom);
  }

  get token(): string {
    return localStorage.getItem('token') ?? '';
  }

  get role(): string {
    return localStorage.getItem('role') ?? '';
  }

  get nom(): string {
    return localStorage.getItem('nom') ?? '';
  }

  isLoggedIn(): boolean {
    return !!this.token;
  }

  logout() {
    localStorage.removeItem('token');
    localStorage.removeItem('role');
    localStorage.removeItem('nom');
  }
}
