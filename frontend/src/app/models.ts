export interface AuthResponse {
  token: string;
  nom: string;
  prenom: string;
  role: string;
  email: string;
  telephone: string;
}

export interface Demande {
  id: number;
  type: string;
  emplacement: string;
  nombrePanneaux: number;
  description: string;
  statut: string;
  clientId: number;
  chefProjetId: number;
}

export interface Devis {
  id: number;
  montantHT: number;
  montantTTC: number;
  statut: string;
}

export interface Intervention {
  id: number;
  demandeId: number;
  chefProjetId: number;
  adresse: string;
  description: string;
  statut: string;
  archivee: boolean;
}
