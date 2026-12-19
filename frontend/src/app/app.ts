import { Component, inject } from '@angular/core';
import { Router, RouterOutlet, RouterLink } from '@angular/router';
import { AuthService } from './auth.service';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, RouterLink],
  template: `
    @if (auth.isLoggedIn()) {
      <nav>
        <a routerLink="/client">Client</a>
        <a routerLink="/admin">Admin</a>
        <a routerLink="/chef">Chef</a>
        <a routerLink="/technicien">Technicien</a>
        <button (click)="logout()">Déconnexion ({{ auth.nom }})</button>
      </nav>
    }
    <router-outlet />
  `
})
export class App {
  auth = inject(AuthService);
  private router = inject(Router);

  logout() {
    this.auth.logout();
    this.router.navigate(['/']);
  }
}
