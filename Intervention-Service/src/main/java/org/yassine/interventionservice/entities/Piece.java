package org.yassine.interventionservice.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pieces")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Piece {
    @Id @GeneratedValue
    private Long id;

    private String reference;
    private String nom;
    private double prixUnitaire;
}
