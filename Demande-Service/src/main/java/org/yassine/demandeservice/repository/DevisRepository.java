package org.yassine.demandeservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.yassine.demandeservice.entities.Devis;

import java.util.Optional;

public interface DevisRepository extends JpaRepository<Devis, Long> {
    Optional<Devis> findByDemandeId(Long demandeId);
}
