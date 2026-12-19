package org.yassine.interventionservice.web;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yassine.interventionservice.dto.InterventionDtos.CreateIntervention;
import org.yassine.interventionservice.dto.InterventionDtos.LignePiece;
import org.yassine.interventionservice.entities.Intervention;
import org.yassine.interventionservice.entities.InterventionPiece;
import org.yassine.interventionservice.entities.StatutIntervention;
import org.yassine.interventionservice.repository.InterventionPieceRepository;
import org.yassine.interventionservice.repository.InterventionRepository;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/interventions")
@RequiredArgsConstructor
public class InterventionController {

    private final InterventionRepository interventionRepository;
    private final InterventionPieceRepository interventionPieceRepository;

    @PostMapping
    public Intervention create(@RequestHeader(value = "X-User-Id", required = false) Long chefProjetId,
                               @RequestHeader(value = "X-User-Role", required = false) String role,
                               @RequestBody CreateIntervention request) {
        requireRole(role, "ChefProjet");
        Intervention intervention = Intervention.builder()
                .demandeId(request.demandeId())
                .chefProjetId(chefProjetId != null ? chefProjetId : request.chefProjetId())
                .adresse(request.adresse())
                .description(request.description())
                .technicienIds(request.technicienIds())
                .statut(StatutIntervention.PLANIFIEE)
                .archivee(false)
                .build();
        Intervention saved = interventionRepository.save(intervention);
        if (request.pieces() != null) {
            for (LignePiece lp : request.pieces()) {
                interventionPieceRepository.save(InterventionPiece.builder()
                        .interventionId(saved.getId())
                        .pieceId(lp.pieceId())
                        .quantite(lp.quantite())
                        .build());
            }
        }
        return saved;
    }

    @GetMapping
    public List<Intervention> list() {
        return interventionRepository.findAll();
    }

    @GetMapping("/{id}")
    public Intervention one(@PathVariable Long id) {
        return get(id);
    }

    @GetMapping("/chef/{chefProjetId}")
    public List<Intervention> byChef(@PathVariable Long chefProjetId) {
        return interventionRepository.findByChefProjetId(chefProjetId);
    }

    @GetMapping("/mes-interventions")
    public List<Intervention> mesInterventions(@RequestHeader("X-User-Id") Long technicienId) {
        return interventionRepository.findByTechnicien(technicienId);
    }

    @GetMapping("/technicien/{technicienId}")
    public List<Intervention> byTechnicien(@PathVariable Long technicienId) {
        return interventionRepository.findByTechnicien(technicienId);
    }

    @GetMapping("/{id}/pieces")
    public List<InterventionPiece> pieces(@PathVariable Long id) {
        return interventionPieceRepository.findByInterventionId(id);
    }

    @PutMapping("/{id}/demarrer")
    public Intervention demarrer(@PathVariable Long id,
                                 @RequestHeader(value = "X-User-Role", required = false) String role) {
        requireRole(role, "Technician");
        Intervention i = get(id);
        i.setStatut(StatutIntervention.EN_COURS);
        i.setDateDebut(LocalDateTime.now());
        return interventionRepository.save(i);
    }

    @PutMapping("/{id}/cloturer")
    public Intervention cloturer(@PathVariable Long id,
                                 @RequestHeader(value = "X-User-Role", required = false) String role) {
        requireRole(role, "Technician");
        Intervention i = get(id);
        i.setStatut(StatutIntervention.CLOTUREE);
        i.setArchivee(true);
        i.setDateFin(LocalDateTime.now());
        return interventionRepository.save(i);
    }

    private Intervention get(Long id) {
        return interventionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Intervention introuvable"));
    }

    private void requireRole(String actual, String expected) {
        if (actual != null && !actual.equals(expected)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Action réservée au rôle " + expected);
        }
    }
}
