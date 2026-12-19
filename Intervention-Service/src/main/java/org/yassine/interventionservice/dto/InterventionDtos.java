package org.yassine.interventionservice.dto;

import java.util.List;

public class InterventionDtos {
    public record LignePiece(Long pieceId, int quantite) {}
    public record CreateIntervention(Long demandeId, Long chefProjetId, String adresse, String description,
                                     List<Long> technicienIds, List<LignePiece> pieces) {}
}
