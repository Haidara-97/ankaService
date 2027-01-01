package com.example.ankaservice.SERVICE;

import com.example.ankaservice.DTO.Response.DTOResponseModificationPhotoProfil;
import com.example.ankaservice.REPOSITORY.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.ankaservice.ENTITY.Utilisateur;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import com.example.ankaservice.DTO.Response.DTOResponseDetailUtilisateur;
import com.example.ankaservice.ENTITY.Role;
import java.util.HashSet;
import java.util.Set;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.ankaservice.DTO.Request.DTORequestChangementMotDePasseAdmin;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final GestionFichierService gestionFichierService;
    private final PasswordEncoder passwordEncoder;

    //Lq methode de modification du photo de profil
    @Transactional(rollbackFor = Exception.class)
    public DTOResponseModificationPhotoProfil modifierPhotoProfil(
            Long idUtilisateur,
            MultipartFile nouvellePhoto
    ) throws IOException {

        Utilisateur utilisateur = utilisateurRepository.findById(idUtilisateur)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable."));

        String anciennePhoto = utilisateur.getPhotoProfil();

        String nouveauChemin = gestionFichierService.enregistrerPhotoProfil(nouvellePhoto);

        utilisateur.setPhotoProfil(nouveauChemin);

        utilisateurRepository.save(utilisateur);

        if (!TransactionSynchronizationManager.isSynchronizationActive()) {
            throw new IllegalStateException("Aucune synchronisation de transaction active.");
        }

        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {

                    @Override
                    public void afterCommit() {

                        if (anciennePhoto != null
                                && !anciennePhoto.isBlank()
                                && gestionFichierService.fichierExiste(anciennePhoto)) {

                            try {
                                gestionFichierService.supprimerFichier(anciennePhoto);
                            } catch (IOException e) {
                                throw new RuntimeException(
                                        "Impossible de supprimer l'ancienne photo.", e
                                );
                            }
                        }
                    }

                    @Override
                    public void afterCompletion(int statut) {

                        if (statut == STATUS_ROLLED_BACK
                                && gestionFichierService.fichierExiste(nouveauChemin)) {

                            try {
                                gestionFichierService.supprimerFichier(nouveauChemin);
                            } catch (IOException e) {
                                throw new RuntimeException(
                                        "Impossible de supprimer la nouvelle photo après échec.", e
                                );
                            }
                        }
                    }
                }
        );

        return new DTOResponseModificationPhotoProfil(
                utilisateur.getIdUtilisateur(),
                nouveauChemin,
                "Photo de profil modifiée avec succès."
        );
    }



    @Transactional(readOnly = true)
    public DTOResponseDetailUtilisateur obtenirMonProfil(Long idUtilisateur) {

        // 1. Rechercher l'utilisateur dans la base de données
        Utilisateur utilisateur = utilisateurRepository.findById(idUtilisateur)
                .orElseThrow(() -> new RuntimeException(
                        "Utilisateur introuvable."
                ));

        // 2. Préparer la liste des rôles
        Set<String> roles = new HashSet<>();

        for (Role role : utilisateur.getRoles()) {
            roles.add(role.getNomRole());
        }

        // 3. Récupérer la ville et le pays
        String nomVille = null;
        String nomPays = null;

        if (utilisateur.getVille() != null) {

            nomVille = utilisateur.getVille().getNomVille();

            if (utilisateur.getVille().getPays() != null) {
                nomPays = utilisateur.getVille().getPays().getName();
            }
        }

        // 4. Construire la réponse
        DTOResponseDetailUtilisateur response =
                new DTOResponseDetailUtilisateur();

        response.setIdUtilisateur(utilisateur.getIdUtilisateur());
        response.setNomUtilisateur(utilisateur.getNom());
        response.setPrenomUtilisateur(utilisateur.getPrenom());
        response.setEmail(utilisateur.getEmail());
        response.setNumeroTelephone(utilisateur.getNumeroTelephone());
        response.setPhotoProfil(utilisateur.getPhotoProfil());
        response.setModeActif(utilisateur.getModeActif());
        response.setStatutUtilisateur(utilisateur.getStatutUtilisateur());
        response.setTelephoneVerifie(utilisateur.isTelephoneVerifie());
        response.setNomVille(nomVille);
        response.setNomPays(nomPays);
        response.setRoles(roles);

        return response;
    }

    //Methode de changement du mot de passe de l administrateur
    @Transactional
    public void changerMotDePasseAdmin(
            Long idUtilisateur,
            DTORequestChangementMotDePasseAdmin renseignement
    ) {

        Utilisateur administrateur = utilisateurRepository.findById(idUtilisateur)
                .orElseThrow(() -> new RuntimeException(
                        "Administrateur introuvable."
                ));

        if (!passwordEncoder.matches(
                renseignement.getAncienMotDePasse(),
                administrateur.getMotDePasse()
        )) {
            throw new IllegalArgumentException(
                    "L'ancien mot de passe est incorrect."
            );
        }

        if (passwordEncoder.matches(
                renseignement.getNouveauMotDePasse(),
                administrateur.getMotDePasse()
        )) {
            throw new IllegalArgumentException(
                    "Le nouveau mot de passe doit être différent de l'ancien."
            );
        }

        administrateur.setMotDePasse(
                passwordEncoder.encode(renseignement.getNouveauMotDePasse())
        );

        administrateur.setChangementMotDePasseObligatoire(false);

        utilisateurRepository.save(administrateur);
    }




}
