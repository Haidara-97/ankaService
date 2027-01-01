package com.example.ankaservice.CONTROLLER;

import com.example.ankaservice.DTO.Request.DTORequestDemande;
import com.example.ankaservice.DTO.Response.DTOResponseDemande;
import com.example.ankaservice.SERVICE.DemandeService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/demandes")
public class DemandeController {

    private final DemandeService demandeService;

    public DemandeController(DemandeService demandeService) {
        this.demandeService = demandeService;
    }

    @PostMapping
    public DTOResponseDemande creerDemande(
            @AuthenticationPrincipal Long idUtilisateur,
            @Valid @RequestBody DTORequestDemande renseignement
    ) {
        return demandeService.creerDemande(idUtilisateur, renseignement);
    }

    @PostMapping("/{idDemande}/rejet")
    public DTOResponseDemande rejeterDemande(
            @AuthenticationPrincipal Long idUtilisateur,
            @PathVariable Long idDemande
    ) {
        return demandeService.rejeterDemande(idUtilisateur, idDemande);
    }

    @PostMapping("/{idDemande}/acceptation")
    public DTOResponseDemande accepterDemande(
            @AuthenticationPrincipal Long idUtilisateur,
            @PathVariable Long idDemande
    ) {
        return demandeService.accepterDemande(idUtilisateur, idDemande);
    }

    @PostMapping("/{idDemande}/annulation")
    public DTOResponseDemande annulerDemande(
            @AuthenticationPrincipal Long idUtilisateur,
            @PathVariable Long idDemande
    ) {
        return demandeService.annulerDemande(idUtilisateur, idDemande);
    }
}
