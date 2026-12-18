package com.example.ankaservice.CONTROLLER;

import com.example.ankaservice.DTO.Request.DTORequestRenvoiCodeOTP;
import com.example.ankaservice.SERVICE.InscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import com.example.ankaservice.DTO.Request.DTORequestInscription;
import com.example.ankaservice.DTO.Response.DTOResponseInscription;
import jakarta.validation.Valid;
import com.example.ankaservice.SERVICE.VerificationTelephoneService;
import com.example.ankaservice.DTO.Request.DTORequestVerificationTelephone;
import com.example.ankaservice.SERVICE.RenvoiCodeOTPService;

import java.io.IOException;


@RestController
@RequestMapping("/api/inscriptions")
@RequiredArgsConstructor
public class InscriptionController {

    private final InscriptionService inscriptionService;
    private final VerificationTelephoneService verificationTelephoneService;
    private final RenvoiCodeOTPService renvoiCodeOTPService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public DTOResponseInscription inscrireUtilisateur(
            @Valid @ModelAttribute DTORequestInscription renseignement
    ) throws IOException {
        return inscriptionService.inscrireUtilisateur(renseignement);
    }

    @PostMapping("/verification-telephone")
    public String verifierTelephone(
            @Valid @RequestBody DTORequestVerificationTelephone renseignement
    ) {
        verificationTelephoneService.verifierCodeOTP(
                renseignement.getIdUtilisateur(),
                renseignement.getCodeOTP()
        );

        return "Votre numéro de téléphone a été vérifié avec succès.";
    }

    @PostMapping("/renvoi-code")
    public String renvoyerCodeOTP(
            @Valid @RequestBody DTORequestRenvoiCodeOTP renseignement
    ) {
        renvoiCodeOTPService.renvoyerCodeOTP(
                renseignement.getIdUtilisateur()
        );

        return "Un nouveau code de vérification a été envoyé.";
    }

}
