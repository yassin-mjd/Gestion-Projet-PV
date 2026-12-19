package org.yassine.demandeservice.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "devis")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Devis {
    @Id @GeneratedValue
    private Long id;

    private Long demandeId;
    private Long chefProjetId;

    private double surface;
    private String orientation;
    private int puissance;
    private double mainOeuvre;

    private double montantHT;
    private double montantTTC;

    @Enumerated(EnumType.STRING)
    private StatutDevis statut;
}
