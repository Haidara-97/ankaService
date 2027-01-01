package com.example.ankaservice.CONTROLLER;

import com.example.ankaservice.DTO.Response.DTOResponseDetailUtilisateur;
import com.example.ankaservice.SERVICE.UtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.ankaservice.DTO.Response.DTOResponseModificationPhotoProfil;
import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.ankaservice.DTO.Request.DTORequestChangementMotDePasseAdmin;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    @PutMapping(
            value = "/photo-profil",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public DTOResponseModificationPhotoProfil modifierPhotoProfil(
            @AuthenticationPrincipal Long idUtilisateur,
            @RequestPart("nouvellePhoto") MultipartFile nouvellePhoto
    ) throws IOException {

        return utilisateurService.modifierPhotoProfil(
                idUtilisateur,
                nouvellePhoto
        );
    }

    @GetMapping("/mon-profil")
    public DTOResponseDetailUtilisateur obtenirMonProfil(
            @AuthenticationPrincipal Long idUtilisateur
    ) {
        return utilisateurService.obtenirMonProfil(idUtilisateur);
    }

    @PutMapping("/changement-mot-de-passe-admin")
    public ResponseEntity<Void> changerMotDePasseAdmin(
            @AuthenticationPrincipal Long idUtilisateur,
            @Valid @RequestBody DTORequestChangementMotDePasseAdmin renseignement
    ) {

        utilisateurService.changerMotDePasseAdmin(
                idUtilisateur,
                renseignement
        );

        return ResponseEntity.noContent().build();
    }

}
