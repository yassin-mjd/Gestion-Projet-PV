import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from './auth.service';

@Component({
  selector: 'app-login',
  imports: [FormsModule],
  template: `
    <h2>Connexion</h2>
    <input [(ngModel)]="login" placeholder="email / téléphone / nom" />
    <input [(ngModel)]="password" type="password" placeholder="mot de passe" />
    <button (click)="submit()">Se connecter</button>
    <p style="color: red">{{ error }}</p>
  `
})
export class Login {
  login = '';
  password = '';
  error = '';
  private auth = inject(AuthService);
  private router = inject(Router);

  submit() {
    this.auth.login(this.login, this.password).subscribe({
      next: (r) => {
        this.auth.setSession(r);
        const home: Record<string, string> = {
          Admin: '/admin',
          ChefProjet: '/chef',
          Technician: '/technicien',
          Client: '/client'
        };
        this.router.navigate([home[r.role] ?? '/client']);
      },
      error: () => (this.error = 'Identifiants invalides')
    });
  }
}
