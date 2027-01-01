package com.example.ankaservice.SERVICE;

import com.example.ankaservice.ENTITY.Role;
import com.example.ankaservice.ENTITY.Utilisateur;
import com.example.ankaservice.REPOSITORY.RoleRepository;
import com.example.ankaservice.REPOSITORY.UtilisateurRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InitialisationSuperAdministrateurService implements ApplicationRunner {

    private final UtilisateurRepository utilisateurRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final org.springframework.core.env.Environment environment;

    public InitialisationSuperAdministrateurService(
            UtilisateurRepository utilisateurRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder,
            org.springframework.core.env.Environment environment
    ) {
        this.utilisateurRepository = utilisateurRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.environment = environment;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {

        // Vérifier si un Super Administrateur existe déjà
        if (utilisateurRepository.existsByRoles_NomRole("SUPER_ADMINISTRATEUR")) {
            System.out.println("Un Super Administrateur existe déjà.");
            return;
        }

        // Récupérer les informations depuis les variables d'environnement
        String prenom = environment.getRequiredProperty("ANKA_ADMIN_PRENOM").trim();
        String nom = environment.getRequiredProperty("ANKA_ADMIN_NOM").trim();
        String telephone = environment.getRequiredProperty("ANKA_ADMIN_TELEPHONE").trim();
        String motDePasse = environment.getRequiredProperty("ANKA_ADMIN_PASSWORD");
        String email = environment.getProperty("ANKA_ADMIN_EMAIL");

        // Nettoyer l'adresse e-mail facultative
        if (email != null) {
            email = email.trim();

            if (email.isEmpty()) {
                email = null;
            }
        }

        // Vérifier les informations obligatoires
        if (prenom.isEmpty() || nom.isEmpty()
                || telephone.isEmpty() || motDePasse.isBlank()) {
            throw new IllegalStateException(
                    "Les informations obligatoires du Super Administrateur sont incomplètes."
            );
        }

        // Vérifier que le numéro de téléphone n'est pas déjà utilisé
        if (utilisateurRepository.existsByNumeroTelephone(telephone)) {
            throw new IllegalStateException(
                    "Ce numéro de téléphone est déjà utilisé par un autre compte."
            );
        }

        // Vérifier que l'e-mail n'est pas déjà utilisé
        if (email != null && utilisateurRepository.existsByEmail(email)) {
            throw new IllegalStateException(
                    "Cette adresse e-mail est déjà utilisée par un autre compte."
            );
        }

        // Récupérer le rôle Super Administrateur
        Role roleSuperAdministrateur = roleRepository
                .findByNomRole("SUPER_ADMINISTRATEUR")
                .orElseThrow(() -> new IllegalStateException(
                        "Le rôle SUPER_ADMINISTRATEUR est absent de la base de données."
                ));

        // Préparer le compte
        Utilisateur superAdministrateur = new Utilisateur();

        superAdministrateur.setPrenom(prenom);
        superAdministrateur.setNom(nom);
        superAdministrateur.setNumeroTelephone(telephone);
        superAdministrateur.setEmail(email);
        superAdministrateur.setMotDePasse(passwordEncoder.encode(motDePasse));
        superAdministrateur.setStatutUtilisateur(
                com.example.ankaservice.ENUM.StatutUtilisateur.ACTIF
        );
        superAdministrateur.setTelephoneVerifie(true);
        superAdministrateur.setModeActif(null);

        // Attribuer le rôle
        superAdministrateur.getRoles().add(roleSuperAdministrateur);

        // Enregistrer le compte
        utilisateurRepository.save(superAdministrateur);

        System.out.println("Super Administrateur initialisé avec succès.");
    }

}
