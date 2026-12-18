package com.example.ankaservice.SERVICE;

import com.example.ankaservice.EXCEPTION.VerificationTelephoneException;
import com.example.ankaservice.REPOSITORY.UtilisateurRepository;
import com.example.ankaservice.REPOSITORY.VerificationTelephoneRepository;
import org.springframework.stereotype.Service;
import java.security.SecureRandom;
import org.springframework.beans.factory.annotation.Value;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import java.security.MessageDigest;
import com.example.ankaservice.SERVICE.TentativeVerificationTelephoneService;
import com.example.ankaservice.ENTITY.Utilisateur;
import com.example.ankaservice.ENTITY.VerificationTelephone;


@Service
public class VerificationTelephoneService {

    private final VerificationTelephoneRepository verificationTelephoneRepository;
    private final SecureRandom generateurAleatoire = new SecureRandom();
    private static final int DUREE_VALIDITE_OTP_MINUTES = 5;
    private final UtilisateurRepository utilisateurRepository;
    private final TentativeVerificationTelephoneService tentativeVerificationTelephoneService;

    public VerificationTelephoneService(
            VerificationTelephoneRepository verificationTelephoneRepository,
            UtilisateurRepository utilisateurRepository,
            TentativeVerificationTelephoneService tentativeVerificationTelephoneService
    ) {
        this.verificationTelephoneRepository = verificationTelephoneRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.tentativeVerificationTelephoneService = tentativeVerificationTelephoneService;
    }

    public String genererCodeOTP() {
        int code = generateurAleatoire.nextInt(1_000_000);
        return String.format("%06d", code);
    }

    @Value("${anka.security.otp.secret}")
    private String cleSecreteOTP;

    public String calculerEmpreinteOTP(String codeOTP) {

        try {
            byte[] cle = Base64.getDecoder().decode(cleSecreteOTP);

            Mac mac = Mac.getInstance("HmacSHA256");

            SecretKeySpec cleSpecifique =
                    new SecretKeySpec(cle, "HmacSHA256");

            mac.init(cleSpecifique);

            byte[] empreinte = mac.doFinal(
                    codeOTP.getBytes(StandardCharsets.UTF_8)
            );

            return Base64.getEncoder().encodeToString(empreinte);

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Impossible de calculer l'empreinte du code OTP.", e
            );
        }
    }

    public VerificationTelephone preparerVerification(
            Utilisateur utilisateur,
            String codeOTP
    ) {


        VerificationTelephone verification = new VerificationTelephone();

        verification.setUtilisateur(utilisateur);
        verification.setCodeOTP(calculerEmpreinteOTP(codeOTP));
        verification.setDateCreation(LocalDateTime.now());
        verification.setDateExpiration(
                LocalDateTime.now().plusMinutes(DUREE_VALIDITE_OTP_MINUTES)
        );
        verification.setUtilise(false);
        verification.setInvalide(false);
        verification.setNombreTentatives(0);

        return verification;
    }

    public VerificationTelephone enregistrerVerification(
            VerificationTelephone verification
    ) {
        return verificationTelephoneRepository.save(verification);
    }

    public void invaliderAnciennesVerifications(Long idUtilisateur) {

        List<VerificationTelephone> verifications =
                verificationTelephoneRepository
                        .findByUtilisateur_IdUtilisateurAndUtiliseFalseAndInvalideFalse(
                                idUtilisateur
                        );

        for (VerificationTelephone verification : verifications) {
            verification.setInvalide(true);
        }

        verificationTelephoneRepository.saveAll(verifications);
    }

    @Transactional
    public String creerEtEnregistrerVerification(Utilisateur utilisateur) {

        invaliderAnciennesVerifications(utilisateur.getIdUtilisateur());

        String codeOTP = genererCodeOTP();

        VerificationTelephone verification =
                preparerVerification(utilisateur, codeOTP);

        enregistrerVerification(verification);

        return codeOTP;
    }

    public List<VerificationTelephone> rechercherVerificationsValides(
            Long idUtilisateur
    ) {
        return verificationTelephoneRepository
                .findByUtilisateur_IdUtilisateurAndUtiliseFalseAndInvalideFalseAndDateExpirationAfter(
                        idUtilisateur,
                        LocalDateTime.now()
                );
    }

    public boolean verifierCorrespondanceOTP(
            String codeSaisi,
            String empreinteStockee
    ) {
        String empreinteCalculee = calculerEmpreinteOTP(codeSaisi);

        return MessageDigest.isEqual(
                empreinteCalculee.getBytes(StandardCharsets.UTF_8),
                empreinteStockee.getBytes(StandardCharsets.UTF_8)
        );
    }


    @Transactional
    public void verifierCodeOTP(Long idUtilisateur, String codeSaisi) {

        if (!formatOTPValide(codeSaisi)) {
            throw new VerificationTelephoneException(
                    "Le code de vérification est incorrect."
            );
        }

        List<VerificationTelephone> verifications =
                rechercherVerificationsValides(idUtilisateur);

        if (verifications.isEmpty()) {
            throw new VerificationTelephoneException(
                    "Code de vérification invalide ou expiré. Veuillez demander un nouveau code."
            );
        }
        VerificationTelephone verification = verifications.get(0);

        //comparaisons entre le code saisi avec l'empreinte enregistrée.
        if (!verifierCorrespondanceOTP(
                codeSaisi,
                verification.getCodeOTP()
        )) {
            tentativeVerificationTelephoneService
                    .enregistrerTentativeIncorrecte(verification.getIdVerification());

            throw new VerificationTelephoneException(
                    "Le code de vérification est incorrect."
            );
        }

        Utilisateur utilisateur = utilisateurRepository.findById(idUtilisateur)
                .orElseThrow(() -> new VerificationTelephoneException(
                        "Impossible de retrouver cet utilisateur."
                ));

        verification.setUtilise(true);
        verificationTelephoneRepository.save(verification);

        utilisateur.setTelephoneVerifie(true);
        utilisateurRepository.save(utilisateur);

    }

    public boolean formatOTPValide(String codeOTP) {
        return codeOTP != null && codeOTP.matches("\\d{6}");
    }

}
