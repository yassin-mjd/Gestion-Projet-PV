package org.yassine.demandeservice.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.yassine.demandeservice.dto.DemandeDtos.EtudeRequest;
import org.yassine.demandeservice.entities.Devis;
import org.yassine.demandeservice.entities.Demande;
import org.yassine.demandeservice.entities.StatutDevis;

@Service
public class DevisService {

    @Value("${devis.prix-panneau}")
    private double prixPanneau;

    @Value("${devis.tva}")
    private double tva;

    public Devis calculer(Demande demande, Long chefProjetId, EtudeRequest etude) {
        double montantHT = (demande.getNombrePanneaux() * prixPanneau) + etude.mainOeuvre();
        double montantTTC = montantHT * (1 + tva);

        return Devis.builder()
                .demandeId(demande.getId())
                .chefProjetId(chefProjetId)
                .surface(etude.surface())
                .orientation(etude.orientation())
                .puissance(etude.puissance())
                .mainOeuvre(etude.mainOeuvre())
                .montantHT(montantHT)
                .montantTTC(montantTTC)
                .statut(StatutDevis.EN_ATTENTE)
                .build();
    }
}
