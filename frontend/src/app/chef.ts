import { Component, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { Demande, Devis, Intervention } from './models';

@Component({
  selector: 'app-chef',
  imports: [FormsModule],
  template: `
    <h2>Espace chef de projet</h2>

    <h3>Mes affectations</h3>
    <ul>
      @for (d of demandes; track d.id) {
        <li>
          #{{ d.id }} {{ d.type }} — {{ d.emplacement }} — {{ d.statut }}
          <button (click)="accepter(d.id)">Accepter</button>
          <button (click)="rejeter(d.id)">Rejeter</button>
        </li>
      }
    </ul>

    <h3>Étude + devis</h3>
    demandeId <input type="number" [(ngModel)]="etude.demandeId" />
    surface <input type="number" [(ngModel)]="etude.surface" />
    orientation <input [(ngModel)]="etude.orientation" />
    puissance <input type="number" [(ngModel)]="etude.puissance" />
    mainOeuvre <input type="number" [(ngModel)]="etude.mainOeuvre" />
    <button (click)="etudier()">Générer devis</button>
    @if (devis) {
      <p>HT = {{ devis.montantHT }} — TTC = {{ devis.montantTTC }}</p>
    }

    <h3>Nouvelle intervention</h3>
    demandeId <input type="number" [(ngModel)]="int.demandeId" />
    adresse <input [(ngModel)]="int.adresse" />
    description <input [(ngModel)]="int.description" />
    technicienIds (csv) <input [(ngModel)]="int.techCsv" />
    <button (click)="creerIntervention()">Créer</button>
  `
})
export class ChefView {
  private http = inject(HttpClient);
  demandes: Demande[] = [];
  etude = { demandeId: 1, surface: 60, orientation: 'SUD', puissance: 4000, mainOeuvre: 5000 };
  int = { demandeId: 1, adresse: '', description: '', techCsv: '3' };
  devis: Devis | null = null;

  constructor() {
    this.load();
  }

  load() {
    this.http.get<Demande[]>('/api/demandes/mes-affectations').subscribe((d) => (this.demandes = d));
  }

  etudier() {
    this.http
      .post<Devis>(`/api/demandes/${this.etude.demandeId}/devis`, {
        surface: this.etude.surface,
        orientation: this.etude.orientation,
        puissance: this.etude.puissance,
        mainOeuvre: this.etude.mainOeuvre
      })
      .subscribe((d) => (this.devis = d));
  }

  accepter(id: number) {
    this.http.post(`/api/demandes/${id}/accepter`, {}).subscribe(() => this.load());
  }

  rejeter(id: number) {
    this.http.post(`/api/demandes/${id}/rejeter`, { motif: 'Rejeté' }).subscribe(() => this.load());
  }

  creerIntervention() {
    const technicienIds = this.int.techCsv
      .split(',')
      .map((s) => Number(s.trim()))
      .filter((n) => !isNaN(n));
    this.http
      .post<Intervention>('/api/interventions', {
        demandeId: this.int.demandeId,
        adresse: this.int.adresse,
        description: this.int.description,
        technicienIds,
        pieces: []
      })
      .subscribe(() => alert('Intervention créée'));
  }
}
