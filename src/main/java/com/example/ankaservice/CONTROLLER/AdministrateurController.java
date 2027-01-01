package com.example.ankaservice.CONTROLLER;

import com.example.ankaservice.DTO.Request.DTORequestCreationAdministrateur;
import com.example.ankaservice.DTO.Response.DTOResponseCreationAdministrateur;
import com.example.ankaservice.SERVICE.AdministrateurService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/administrateurs")
@RequiredArgsConstructor

public class AdministrateurController {

    private final AdministrateurService administrateurService;

    @PostMapping
    public ResponseEntity<DTOResponseCreationAdministrateur> creerAdministrateur(
            @Valid @RequestBody DTORequestCreationAdministrateur renseignement) {

        DTOResponseCreationAdministrateur response =
                administrateurService.creerAdministrateur(renseignement);

        return ResponseEntity.ok(response);
    }


}
