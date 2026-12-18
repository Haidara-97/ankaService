package com.example.ankaservice.CONTROLLER;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestSecuriteController {
    @GetMapping("/test-securite")
    public String testerSecurite() {
        return "Accès autorisé : la route fonctionne.";
    }

}
