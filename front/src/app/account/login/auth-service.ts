import {inject, Injectable, signal} from '@angular/core';
import {catchError, EMPTY, Observable, tap} from 'rxjs';
import {Router} from '@angular/router';
import {User} from './User';
import {AuthRequest} from './AuthRequest';
import {AuthResponse} from './AuthResponse';
import {ApiService} from '../../api-service';

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  api = inject(ApiService);
  router = inject(Router);

  private user = signal<User|null>(null);
  private tokenKey = 'auth_token';

  login(authRequest: AuthRequest): Observable<AuthResponse> {
    return this.api.post<AuthResponse>('auth/login', authRequest).pipe(
      tap(response => {
        this.setToken(response.token);
        this.user.set(response.user);
        this.router.navigate(['/']);
      })
    );
  }

  logout() {
    this.removeToken();
    this.user.set(null);
  }

  setToken(token: string) {
    localStorage.setItem(this.tokenKey, token);
  }

  getToken(): string|null {
    return localStorage.getItem(this.tokenKey);
  }

  getUser(): User|null {
    return this.user();
  }

  removeToken() {
    localStorage.removeItem(this.tokenKey);
  }

  loadUserFromToken(): Observable<User> {
    return this.api.get<User>('auth/me').pipe(
      tap(response => {
        this.user.set(response);
      }),
      catchError(() => {
        this.removeToken();
        this.router.navigate(['/']);
        return EMPTY;
      })
    )
  }

}
