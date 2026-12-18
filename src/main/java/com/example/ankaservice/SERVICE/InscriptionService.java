package com.example.ankaservice.SERVICE;


import com.example.ankaservice.ENTITY.Role;
import com.example.ankaservice.ENTITY.Utilisateur;
import com.example.ankaservice.ENTITY.Ville;
import com.example.ankaservice.ENUM.ModeActif;
import com.example.ankaservice.ENUM.StatutUtilisateur;
import com.example.ankaservice.REPOSITORY.RoleRepository;
import com.example.ankaservice.REPOSITORY.UtilisateurRepository;
import com.example.ankaservice.REPOSITORY.VilleRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.ankaservice.DTO.Request.DTORequestInscription;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.Phonenumber;
import com.google.i18n.phonenumbers.NumberParseException;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.transaction.annotation.Transactional;
import com.example.ankaservice.DTO.Response.DTOResponseInscription;
import com.example.ankaservice.EXCEPTION.InscriptionException;

import java.io.IOException;

@Service
public class InscriptionService {

    private final UtilisateurRepository utilisateurRepository;
    private final VilleRepository villeRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final VerificationTelephoneService verificationTelephoneService;
    private final ApplicationEventPublisher eventPublisher;
    private final GestionFichierService gestionFichierService;

    public InscriptionService(
            UtilisateurRepository utilisateurRepository,
            VilleRepository villeRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder,
            VerificationTelephoneService verificationTelephoneService,
            ApplicationEventPublisher eventPublisher,
            GestionFichierService gestionFichierService
    ) {
        this.utilisateurRepository = utilisateurRepository;
        this.villeRepository = villeRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.verificationTelephoneService = verificationTelephoneService;
        this.eventPublisher = eventPublisher;
        this.gestionFichierService = gestionFichierService;
    }


    public void verifierNumeroTelephoneDisponible(String numeroTelephone) {
        if (utilisateurRepository.existsByNumeroTelephone(numeroTelephone)) {
            throw new InscriptionException(
                    "Ce numéro de téléphone est déjà utilisé."
            );
        }
    }


    public void verifierEmailDisponible(String email) {
        String emailNormalise = normaliserEmail(email);

        if (emailNormalise != null
                && utilisateurRepository.existsByEmail(emailNormalise)) {

            throw new InscriptionException(
                    "Cette adresse e-mail est déjà utilisée."
            );
        }
    }

    public Ville rechercherVille(Long idVille) {
        return villeRepository.findById(idVille)
                .orElseThrow(() -> new InscriptionException(
                        "La ville sélectionnée n'existe pas."
                ));
    }

    public Role rechercherRoleUtilisateurSimple() {
        return roleRepository.findByNomRole("UTILISATEUR_SIMPLE")
                .orElseThrow(() -> new IllegalStateException(
                        "Le rôle UTILISATEUR_SIMPLE est introuvable."
                ));
    }


    public void attribuerRoleUtilisateurSimple(Utilisateur utilisateur) {
        Role role = rechercherRoleUtilisateurSimple();

        utilisateur.getRoles().add(role);
    }


    public String encoderMotDePasse(String motDePasse) {
        return passwordEncoder.encode(motDePasse);
    }


    public Utilisateur preparerUtilisateur(DTORequestInscription renseignement) {

        Utilisateur utilisateur = new Utilisateur();

        utilisateur.setPrenom(renseignement.getPrenom());
        utilisateur.setNom(renseignement.getNom());
        String numeroNormalise = normaliserNumeroTelephone(
                renseignement.getNumeroTelephone(),
                renseignement.getCodePays()
        );

        utilisateur.setNumeroTelephone(numeroNormalise);
        verifierNumeroTelephoneDisponible(numeroNormalise);
        utilisateur.setMotDePasse(encoderMotDePasse(renseignement.getMotDePasse()));
        utilisateur.setEmail(normaliserEmail(renseignement.getEmail()));
        verifierEmailDisponible(utilisateur.getEmail());
        utilisateur.setPhotoProfil(null);
        utilisateur.setVille(rechercherVille(renseignement.getIdVille()));

        utilisateur.setTelephoneVerifie(false);


        utilisateur.setStatutUtilisateur(StatutUtilisateur.ACTIF);
        utilisateur.setModeActif(ModeActif.UTILISATEUR_SIMPLE);

        attribuerRoleUtilisateurSimple(utilisateur);


        return utilisateur;
    }


    public Utilisateur enregistrerUtilisateur(Utilisateur utilisateur) {
        return utilisateurRepository.save(utilisateur);
    }

    public String normaliserEmail(String email) {
        if (email == null || email.isBlank()) {
            return null;
        }

        return email.trim().toLowerCase();
    }

    public String normaliserNumeroTelephone(String numeroTelephone, String codePays) {

        try {
            PhoneNumberUtil phoneNumberUtil = PhoneNumberUtil.getInstance();

            Phonenumber.PhoneNumber numero =
                    phoneNumberUtil.parse(
                            numeroTelephone.trim(),
                            codePays.trim().toUpperCase()
                    );

            if (!phoneNumberUtil.isValidNumber(numero)) {
                throw new InscriptionException(
                        "Le numéro de téléphone est invalide pour le pays sélectionné."
                );
            }

            return phoneNumberUtil.format(
                    numero,
                    PhoneNumberUtil.PhoneNumberFormat.E164
            );

        } catch (NumberParseException e) {
            throw new InscriptionException(
                    "Impossible de reconnaître ce numéro de téléphone."
            );
        }
    }


    @Transactional(rollbackFor = Exception.class)
    public DTOResponseInscription inscrireUtilisateur(
            DTORequestInscription renseignement
    ) throws IOException {

        // 1. Préparer les informations de l'utilisateur
        Utilisateur utilisateur = preparerUtilisateur(renseignement);

        // 2. Préparer le chemin de la photo
        String cheminPhotoProfil = null;

        try {

            // 3. Enregistrer la photo si elle a été fournie
            if (renseignement.getPhotoProfil() != null
                    && !renseignement.getPhotoProfil().isEmpty()) {

                cheminPhotoProfil =
                        gestionFichierService.enregistrerPhotoProfil(
                                renseignement.getPhotoProfil()
                        );

                utilisateur.setPhotoProfil(cheminPhotoProfil);
            }

            // 4. Enregistrer l'utilisateur dans la base de données
            Utilisateur utilisateurEnregistre =
                    enregistrerUtilisateur(utilisateur);

            // 5. Générer et enregistrer le code OTP
            String codeOTP =
                    verificationTelephoneService.creerEtEnregistrerVerification(
                            utilisateurEnregistre
                    );

            // 6. Publier l'événement pour déclencher l'envoi du code
            eventPublisher.publishEvent(
                    new CodeOTPEvent(
                            utilisateurEnregistre.getNumeroTelephone(),
                            codeOTP
                    )
            );

            // 7. Préparer la réponse
            return new DTOResponseInscription(
                    utilisateurEnregistre.getIdUtilisateur(),
                    "Inscription enregistrée. Veuillez vérifier votre numéro de téléphone.",
                    false
            );

        } catch (IOException | RuntimeException e) {

            // 8. Supprimer la photo si une erreur survient
            if (cheminPhotoProfil != null) {
                try {
                    gestionFichierService.supprimerFichier(cheminPhotoProfil);
                } catch (IOException erreurSuppression) {
                    e.addSuppressed(erreurSuppression);
                }
            }

            throw e;
        }
    }




}
