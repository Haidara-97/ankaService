package com.example.ankaservice.SERVICE;

import com.example.ankaservice.ENTITY.Utilisateur;
import com.example.ankaservice.REPOSITORY.UtilisateurRepository;
import com.example.ankaservice.REPOSITORY.VerificationTelephoneRepository;
import org.springframework.context.ApplicationEventPublisher;
import com.example.ankaservice.EXCEPTION.VerificationTelephoneException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
public class RenvoiCodeOTPService {

    private final UtilisateurRepository utilisateurRepository;
    private final VerificationTelephoneRepository verificationTelephoneRepository;
    private final VerificationTelephoneService verificationTelephoneService;
    private final ApplicationEventPublisher eventPublisher;

    public RenvoiCodeOTPService(
            UtilisateurRepository utilisateurRepository,
            VerificationTelephoneRepository verificationTelephoneRepository,
            VerificationTelephoneService verificationTelephoneService,
            ApplicationEventPublisher eventPublisher
    ) {
        this.utilisateurRepository = utilisateurRepository;
        this.verificationTelephoneRepository = verificationTelephoneRepository;
        this.verificationTelephoneService = verificationTelephoneService;
        this.eventPublisher = eventPublisher;
    }

    private static final int DELAI_RENVOI_SECONDES = 60;

    @Transactional
    public void renvoyerCodeOTP(Long idUtilisateur) {

        Utilisateur utilisateur = utilisateurRepository.trouverParIdAvecVerrou(idUtilisateur)
                .orElseThrow(() -> new VerificationTelephoneException(
                        "Impossible de retrouver cet utilisateur."
                ));

        if (utilisateur.isTelephoneVerifie()) {
            throw new VerificationTelephoneException(
                    "Ce numéro de téléphone est déjà vérifié."
            );
        }

        verificationTelephoneRepository
                .findTopByUtilisateur_IdUtilisateurOrderByDateCreationDesc(idUtilisateur)
                .ifPresent(derniereVerification -> {

                    LocalDateTime limite =
                            derniereVerification.getDateCreation()
                                    .plusSeconds(DELAI_RENVOI_SECONDES);

                    if (LocalDateTime.now().isBefore(limite)) {
                        throw new VerificationTelephoneException(
                                "Veuillez patienter avant de demander un nouveau code."
                        );
                    }
                });

        String codeOTP =
                verificationTelephoneService.creerEtEnregistrerVerification(utilisateur);

        eventPublisher.publishEvent(
                new CodeOTPEvent(utilisateur.getNumeroTelephone(), codeOTP)
        );
    }

}
