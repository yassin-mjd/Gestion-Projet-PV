package org.yassine.interventionservice.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "interventions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Intervention {
    @Id @GeneratedValue
    private Long id;

    private Long demandeId;
    private Long chefProjetId;

    private String adresse;
    private String description;

    @ElementCollection
    @CollectionTable(name = "intervention_techniciens", joinColumns = @JoinColumn(name = "intervention_id"))
    @Column(name = "technicien_id")
    private List<Long> technicienIds;

    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;

    @Enumerated(EnumType.STRING)
    private StatutIntervention statut;

    private boolean archivee;
}
