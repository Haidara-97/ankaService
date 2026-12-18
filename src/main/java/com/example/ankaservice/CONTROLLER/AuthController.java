package com.example.ankaservice.CONTROLLER;


import com.example.ankaservice.DTO.Request.DTORequestConnexion;
import com.example.ankaservice.DTO.Request.DTORequestRenouvellementToken;
import com.example.ankaservice.DTO.Response.DTOResponseConnexion;
import com.example.ankaservice.DTO.Response.DTOResponseRenouvellementToken;
import com.example.ankaservice.SERVICE.AuthService;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/auth/connexion")
    public DTOResponseConnexion connecter(
            @RequestBody DTORequestConnexion demande
    ) throws Exception {
        return authService.connecter(demande);
    }

    @PostMapping("/auth/renouvellement")
    public DTOResponseRenouvellementToken renouvelerSession(
            @RequestBody DTORequestRenouvellementToken demande
    ) throws Exception {
        return authService.renouvelerSession(demande);
    }

}
