package com.example.ankaservice.SERVICE;


import com.example.ankaservice.ENTITY.VerificationTelephone;
import com.example.ankaservice.REPOSITORY.VerificationTelephoneRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Propagation;

@Service
public class TentativeVerificationTelephoneService {

    private static final int NOMBRE_MAX_TENTATIVES = 5;
    private final VerificationTelephoneRepository verificationTelephoneRepository;

    public TentativeVerificationTelephoneService(
            VerificationTelephoneRepository verificationTelephoneRepository
    ) {
        this.verificationTelephoneRepository = verificationTelephoneRepository;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void enregistrerTentativeIncorrecte(
            Long idVerification
    ) {
        VerificationTelephone verification =
                verificationTelephoneRepository.findById(idVerification)
                        .orElseThrow(() -> new IllegalStateException(
                                "Vérification téléphonique introuvable."
                        ));

        verification.setNombreTentatives(
                verification.getNombreTentatives() + 1
        );

        if (verification.getNombreTentatives() >= NOMBRE_MAX_TENTATIVES) {
            verification.setInvalide(true);
        }

        verificationTelephoneRepository.save(verification);
    }

}
