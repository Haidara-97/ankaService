package com.example.ankaservice.SERVICE;


import com.example.ankaservice.DTO.Request.DTORequestCreationAdministrateur;
import com.example.ankaservice.DTO.Response.DTOResponseCreationAdministrateur;
import com.example.ankaservice.ENTITY.Role;
import com.example.ankaservice.ENTITY.Utilisateur;
import com.example.ankaservice.ENUM.StatutUtilisateur;
import com.example.ankaservice.REPOSITORY.RoleRepository;
import com.example.ankaservice.REPOSITORY.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Service
@RequiredArgsConstructor
public class AdministrateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final GenerateurMotDePasseService generateurMotDePasseService;
    private final EmailService emailService;

    @Transactional
    public DTOResponseCreationAdministrateur creerAdministrateur(
            DTORequestCreationAdministrateur renseignement) {

        // 1. Vérifier si le numéro de téléphone existe déjà
        if (utilisateurRepository.existsByNumeroTelephone(
                renseignement.getNumeroTelephone())) {
            throw new IllegalArgumentException(
                    "Ce numéro de téléphone est déjà utilisé."
            );
        }

        // 2. Vérifier si l'adresse e-mail existe déjà
        if (renseignement.getEmail() != null
                && !renseignement.getEmail().isBlank()
                && utilisateurRepository.existsByEmail(
                renseignement.getEmail())) {
            throw new IllegalArgumentException(
                    "Cette adresse e-mail est déjà utilisée."
            );
        }

        // 3. Récupérer le rôle ADMINISTRATEUR
        Role roleAdministrateur = roleRepository
                .findByNomRole("ADMINISTRATEUR")
                .orElseThrow(() -> new IllegalStateException(
                        "Le rôle ADMINISTRATEUR est absent de la base de données."
                ));

        // 4. Générer le mot de passe temporaire
        String motDePasseTemporaire =
                generateurMotDePasseService.genererMotDePasse();

        // 5. Préparer le nouvel administrateur
        Utilisateur administrateur = new Utilisateur();

        administrateur.setPrenom(renseignement.getPrenom().trim());
        administrateur.setNom(renseignement.getNom().trim());
        administrateur.setNumeroTelephone(
                renseignement.getNumeroTelephone().trim());
        administrateur.setEmail(
                renseignement.getEmail() == null
                        || renseignement.getEmail().isBlank()
                        ? null
                        : renseignement.getEmail().trim()
        );

        administrateur.setMotDePasse(
                passwordEncoder.encode(motDePasseTemporaire)
        );

        administrateur.setStatutUtilisateur(StatutUtilisateur.ACTIF);
        administrateur.setTelephoneVerifie(true);
        administrateur.setModeActif(null);
        administrateur.setChangementMotDePasseObligatoire(true);

        administrateur.getRoles().add(roleAdministrateur);

        // 6. Enregistrer le compte
        utilisateurRepository.save(administrateur);

        // 7. Envoyer le mot de passe temporaire par e-mail
        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {

                    @Override
                    public void afterCommit() {

                        emailService.envoyerMotDePasseTemporaire(
                                administrateur.getEmail(),
                                administrateur.getPrenom(),
                                motDePasseTemporaire
                        );
                    }
                }
        );

        // 7. Préparer la réponse
        DTOResponseCreationAdministrateur response =
                new DTOResponseCreationAdministrateur();

        response.setIdUtilisateur(administrateur.getIdUtilisateur());
        response.setPrenom(administrateur.getPrenom());
        response.setNom(administrateur.getNom());
        response.setNumeroTelephone(administrateur.getNumeroTelephone());
        response.setEmail(administrateur.getEmail());
        response.setMotDePasseTemporaire(motDePasseTemporaire);
        response.setMessage(
                "Administrateur créé avec succès. "
                        + "Le changement du mot de passe est obligatoire à la première connexion."
        );

        return response;
    }



}
