import { Component, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { Demande } from './models';

@Component({
  selector: 'app-client',
  imports: [FormsModule],
  template: `
    <h2>Espace client</h2>
    <h3>Nouvelle demande</h3>
    <select [(ngModel)]="type">
      <option>INSTALLATION</option>
      <option>MAINTENANCE</option>
    </select>
    <input [(ngModel)]="emplacement" placeholder="Emplacement" />
    <input [(ngModel)]="nombrePanneaux" type="number" placeholder="Nb panneaux" />
    <input [(ngModel)]="description" placeholder="Description" />
    <button (click)="creer()">Créer la demande</button>

    <h3>Mes demandes</h3>
    <ul>
      @for (d of demandes; track d.id) {
        <li>#{{ d.id }} {{ d.type }} — {{ d.emplacement }} — {{ d.statut }}</li>
      }
    </ul>
  `
})
export class ClientView {
  private http = inject(HttpClient);
  type = 'INSTALLATION';
  emplacement = '';
  nombrePanneaux = 1;
  description = '';
  demandes: Demande[] = [];

  constructor() {
    this.load();
  }

  load() {
    this.http.get<Demande[]>('/api/demandes/mes').subscribe((d) => (this.demandes = d));
  }

  creer() {
    this.http
      .post<Demande>('/api/demandes', {
        type: this.type,
        emplacement: this.emplacement,
        nombrePanneaux: this.nombrePanneaux,
        description: this.description
      })
      .subscribe(() => this.load());
  }
}
