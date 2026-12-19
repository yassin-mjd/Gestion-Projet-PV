package org.yassine.interventionservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.yassine.interventionservice.entities.Piece;

public interface PieceRepository extends JpaRepository<Piece, Long> {
}
