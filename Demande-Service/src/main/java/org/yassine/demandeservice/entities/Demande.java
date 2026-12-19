package org.yassine.demandeservice.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "demandes")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Demande {
    @Id @GeneratedValue
    private Long id;

    @Enumerated(EnumType.STRING)
    private TypeDemande type;

    private String emplacement;
    private int nombrePanneaux;
    private String description;

    @Enumerated(EnumType.STRING)
    private StatutDemande statut;

    private Long clientId;
    private Long chefProjetId;

    private boolean archivee;
    private String motifRejet;

    private LocalDateTime dateCreation;
}
