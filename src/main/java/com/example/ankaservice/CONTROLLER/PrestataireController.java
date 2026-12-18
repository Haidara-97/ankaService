
package com.example.ankaservice.CONTROLLER;

import com.example.ankaservice.DTO.Request.DTORequestPrestataire;
import com.example.ankaservice.SERVICE.GestionProfilPrestataireService;
import com.example.ankaservice.DTO.Response.DTOResponsePrestataire;

import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/prestataires")
public class PrestataireController {

    private final GestionProfilPrestataireService gestionProfilPrestataireService;

    public PrestataireController(
            GestionProfilPrestataireService gestionProfilPrestataireService) {
        this.gestionProfilPrestataireService = gestionProfilPrestataireService;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<DTOResponsePrestataire> creerProfilPrestataire(
            @AuthenticationPrincipal Long idUtilisateur,
            @Valid @RequestPart("renseignement") DTORequestPrestataire renseignement,
            @RequestPart("pieceIdentite") MultipartFile pieceIdentite)
            throws IOException {

        DTOResponsePrestataire reponse =
                gestionProfilPrestataireService.creerProfilPrestataire(
                        idUtilisateur,
                        renseignement,
                        pieceIdentite
                );

        return ResponseEntity.ok(reponse);
    }



}
