package com.example.ankaservice.CONTROLLER;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ExceptionHandler;
import com.example.ankaservice.EXCEPTION.PublicationPorteFolioException;
import com.example.ankaservice.DTO.Request.DTORequestMediaPorteFolio;
import com.example.ankaservice.DTO.Response.DTOResponseMediaPorteFolio;
import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.RequestPart;
import java.io.IOException;
import com.example.ankaservice.DTO.Request.DTORequestPorteFolioPrestataire;
import com.example.ankaservice.DTO.Response.DTOResponsePorteFolioPrestataire;
import com.example.ankaservice.SERVICE.GestionPorteFolioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/portfolios")
public class PorteFolioController {

    private final GestionPorteFolioService gestionPorteFolioService;

    public PorteFolioController(
            GestionPorteFolioService gestionPorteFolioService) {

        this.gestionPorteFolioService = gestionPorteFolioService;
    }

    @PostMapping
    public ResponseEntity<DTOResponsePorteFolioPrestataire> creerPorteFolio(
            @AuthenticationPrincipal Long idUtilisateur,
            @Valid @RequestBody DTORequestPorteFolioPrestataire renseignement) {

        DTOResponsePorteFolioPrestataire reponse =
                gestionPorteFolioService.creerPorteFolio(
                        idUtilisateur, renseignement);

        return ResponseEntity.status(HttpStatus.CREATED).body(reponse);
    }
    @PostMapping(
            value = "/medias/photos",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<DTOResponseMediaPorteFolio> ajouterPhoto(

            @AuthenticationPrincipal Long idUtilisateur,
            @Valid @RequestPart("renseignement")
            DTORequestMediaPorteFolio renseignement,
            @RequestPart("fichier") MultipartFile fichier

    )
            throws IOException {

        DTOResponseMediaPorteFolio reponse =
                gestionPorteFolioService.ajouterMedia(
                        idUtilisateur,
                        renseignement,
                        fichier,
                        "IMAGE");

        return ResponseEntity.status(HttpStatus.CREATED).body(reponse);
    }
    @PostMapping(
            value = "/medias/videos",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<DTOResponseMediaPorteFolio> ajouterVideo(

            @AuthenticationPrincipal Long idUtilisateur,
            @Valid @RequestPart("renseignement")
            DTORequestMediaPorteFolio renseignement,
            @RequestPart("fichier") MultipartFile fichier

    ) throws IOException {

        DTOResponseMediaPorteFolio reponse =
                gestionPorteFolioService.ajouterMedia(
                        idUtilisateur,
                        renseignement,
                        fichier,
                        "VIDEO");

        return ResponseEntity.status(HttpStatus.CREATED).body(reponse);
    }
    @PatchMapping("/{idPorteFolio}/publication")
    public ResponseEntity<Void> publierPorteFolio(
            @AuthenticationPrincipal Long idUtilisateur,
            @PathVariable("idPorteFolio") Long idPorteFolio) {

        gestionPorteFolioService.publierPorteFolio(
                idUtilisateur, idPorteFolio);

        return ResponseEntity.noContent().build();
    }
    @ExceptionHandler(PublicationPorteFolioException.class)
    public ResponseEntity<String> gererErreurPublication(
            PublicationPorteFolioException exception) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(exception.getMessage());
    }
}