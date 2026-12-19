import { Component, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Intervention } from './models';

@Component({
  selector: 'app-technicien',
  template: `
    <h2>Espace technicien</h2>
    <h3>Mes interventions</h3>
    <ul>
      @for (i of interventions; track i.id) {
        <li>
          #{{ i.id }} {{ i.adresse }} — {{ i.statut }}
          <button (click)="demarrer(i.id)">Démarrer</button>
          <button (click)="cloturer(i.id)">Clôturer</button>
        </li>
      }
    </ul>
  `
})
export class TechnicienView {
  private http = inject(HttpClient);
  interventions: Intervention[] = [];

  constructor() {
    this.load();
  }

  load() {
    this.http.get<Intervention[]>('/api/interventions/mes-interventions').subscribe((i) => (this.interventions = i));
  }

  demarrer(id: number) {
    this.http.put(`/api/interventions/${id}/demarrer`, null).subscribe(() => this.load());
  }

  cloturer(id: number) {
    this.http.put(`/api/interventions/${id}/cloturer`, null).subscribe(() => this.load());
  }
}
