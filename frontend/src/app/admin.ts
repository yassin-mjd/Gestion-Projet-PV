import { Component, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { Demande } from './models';

@Component({
  selector: 'app-admin',
  imports: [FormsModule],
  template: `
    <h2>Espace admin</h2>
    <h3>Demandes en attente</h3>
    <ul>
      @for (d of demandes; track d.id) {
        <li>
          #{{ d.id }} {{ d.type }} — {{ d.emplacement }} — client {{ d.clientId }}
          <input type="number" [(ngModel)]="chefIds[d.id]" placeholder="chefId" />
          <button (click)="affecter(d.id)">Affecter</button>
        </li>
      }
    </ul>
  `
})
export class AdminView {
  private http = inject(HttpClient);
  demandes: Demande[] = [];
  chefIds: { [id: number]: number } = {};

  constructor() {
    this.load();
  }

  load() {
    this.http.get<Demande[]>('/api/demandes?statut=EN_ATTENTE').subscribe((d) => (this.demandes = d));
  }

  affecter(id: number) {
    this.http.put(`/api/demandes/${id}/affecter`, { chefProjetId: this.chefIds[id] }).subscribe(() => this.load());
  }
}
