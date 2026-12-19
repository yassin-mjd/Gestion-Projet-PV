package org.yassine.interventionservice.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "intervention_pieces")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class InterventionPiece {
    @Id @GeneratedValue
    private Long id;

    private Long interventionId;
    private Long pieceId;
    private int quantite;
}
