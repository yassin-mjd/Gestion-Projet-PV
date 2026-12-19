package org.yassine.interventionservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.yassine.interventionservice.entities.InterventionPiece;

import java.util.List;

public interface InterventionPieceRepository extends JpaRepository<InterventionPiece, Long> {
    List<InterventionPiece> findByInterventionId(Long interventionId);
}
