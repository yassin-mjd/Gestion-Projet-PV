package org.yassine.demandeservice.web;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yassine.demandeservice.dto.DemandeDtos.*;
import org.yassine.demandeservice.entities.*;
import org.yassine.demandeservice.repository.DemandeRepository;
import org.yassine.demandeservice.repository.DevisRepository;
import org.yassine.demandeservice.service.DevisService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/demandes")
@RequiredArgsConstructor
public class DemandeController {

    private final DemandeRepository demandeRepository;
    private final DevisRepository devisRepository;
    private final DevisService devisService;

    @PostMapping
    public Demande create(@RequestHeader(value = "X-User-Id", required = false) Long clientId,
                          @RequestBody CreateDemande request) {
        Demande demande = Demande.builder()
                .clientId(clientId != null ? clientId : request.clientId())
                .type(request.type())
                .emplacement(request.emplacement())
                .nombrePanneaux(request.nombrePanneaux())
                .description(request.description())
                .statut(StatutDemande.EN_ATTENTE)
                .archivee(false)
                .dateCreation(LocalDateTime.now())
                .build();
        return demandeRepository.save(demande);
    }

    @GetMapping
    public List<Demande> list(@RequestParam(required = false) StatutDemande statut) {
        return statut == null ? demandeRepository.findAll() : demandeRepository.findByStatut(statut);
    }

    @GetMapping("/mes")
    public List<Demande> mesDemandes(@RequestHeader("X-User-Id") Long clientId) {
        return demandeRepository.findByClientId(clientId);
    }

    @PutMapping("/{id}/affecter")
    public Demande affecter(@PathVariable Long id,
                            @RequestHeader(value = "X-User-Role", required = false) String role,
                            @RequestBody AffecterRequest request) {
        requireRole(role, "Admin");
        Demande demande = get(id);
        demande.setChefProjetId(request.chefProjetId());
        demande.setStatut(StatutDemande.ASSIGNEE);
        return demandeRepository.save(demande);
    }

    @GetMapping("/mes-affectations")
    public List<Demande> mesAffectations(@RequestHeader("X-User-Id") Long chefProjetId) {
        return demandeRepository.findByChefProjetId(chefProjetId);
    }

    @GetMapping("/chef/{chefProjetId}")
    public List<Demande> affectationsParChef(@PathVariable Long chefProjetId) {
        return demandeRepository.findByChefProjetId(chefProjetId);
    }

    @PostMapping("/{id}/devis")
    public Devis etudier(@PathVariable Long id,
                         @RequestHeader(value = "X-User-Id", required = false) Long chefProjetId,
                         @RequestHeader(value = "X-User-Role", required = false) String role,
                         @RequestParam(required = false) Long chefProjetIdParam,
                         @RequestBody EtudeRequest request) {
        requireRole(role, "ChefProjet");
        Long chef = chefProjetId != null ? chefProjetId : chefProjetIdParam;
        if (chef == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "chefProjetId manquant");
        }
        Demande demande = get(id);
        Devis devis = devisRepository.save(devisService.calculer(demande, chef, request));
        demande.setStatut(StatutDemande.EN_ETUDE);
        demandeRepository.save(demande);
        return devis;
    }

    @PostMapping("/{id}/accepter")
    public Demande accepter(@PathVariable Long id,
                            @RequestHeader(value = "X-User-Role", required = false) String role) {
        requireRole(role, "ChefProjet");
        Demande demande = get(id);
        Devis devis = devisRepository.findByDemandeId(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Devis introuvable"));
        devis.setStatut(StatutDevis.ACCEPTE);
        devisRepository.save(devis);
        demande.setStatut(StatutDemande.ACCEPTEE);
        return demandeRepository.save(demande);
    }

    @PostMapping("/{id}/rejeter")
    public Demande rejeter(@PathVariable Long id,
                           @RequestHeader(value = "X-User-Role", required = false) String role,
                           @RequestBody RejetRequest request) {
        requireRole(role, "ChefProjet");
        Demande demande = get(id);
        demande.setStatut(StatutDemande.REJETEE);
        demande.setArchivee(true);
        demande.setMotifRejet(request.motif());
        devisRepository.findByDemandeId(id).ifPresent(d -> {
            d.setStatut(StatutDevis.REFUSE);
            devisRepository.save(d);
        });
        return demandeRepository.save(demande);
    }

    private Demande get(Long id) {
        return demandeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Demande introuvable"));
    }

    private void requireRole(String actual, String expected) {
        if (actual != null && !actual.equals(expected)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Action réservée au rôle " + expected);
        }
    }
}
