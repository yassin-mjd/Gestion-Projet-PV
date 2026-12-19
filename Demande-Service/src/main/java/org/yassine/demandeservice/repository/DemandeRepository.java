package org.yassine.demandeservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.yassine.demandeservice.entities.Demande;
import org.yassine.demandeservice.entities.StatutDemande;

import java.util.List;

public interface DemandeRepository extends JpaRepository<Demande, Long> {
    List<Demande> findByStatut(StatutDemande statut);
    List<Demande> findByChefProjetId(Long chefProjetId);
    List<Demande> findByClientId(Long clientId);
}
