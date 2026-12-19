package org.yassine.demandeservice.dto;

import org.yassine.demandeservice.entities.TypeDemande;

public class DemandeDtos {
    public record CreateDemande(Long clientId, TypeDemande type, String emplacement, int nombrePanneaux, String description) {}
    public record AffecterRequest(Long chefProjetId) {}
    public record EtudeRequest(double surface, String orientation, int puissance, double mainOeuvre) {}
    public record RejetRequest(String motif) {}
}
