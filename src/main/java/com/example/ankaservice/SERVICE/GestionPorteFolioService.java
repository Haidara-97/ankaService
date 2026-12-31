package com.example.ankaservice.SERVICE;
import com.example.ankaservice.ENUM.StatutVerificationProfil;
import com.example.ankaservice.EXCEPTION.PublicationPorteFolioException;
import com.example.ankaservice.ENTITY.MediaPorteFolio;
import com.example.ankaservice.DTO.Request.DTORequestMediaPorteFolio;
import com.example.ankaservice.DTO.Response.DTOResponseMediaPorteFolio;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import com.example.ankaservice.REPOSITORY.PorteFolioPrestataireRepository;
import com.example.ankaservice.REPOSITORY.PrestataireRepository;
import org.springframework.stereotype.Service;
import com.example.ankaservice.DTO.Request.DTORequestPorteFolioPrestataire;
import com.example.ankaservice.DTO.Response.DTOResponsePorteFolioPrestataire;
import com.example.ankaservice.ENTITY.PorteFolioPrestataire;
import com.example.ankaservice.ENTITY.Prestataire;
import com.example.ankaservice.ENUM.StatutPorteFolio;
import com.example.ankaservice.EXCEPTION.AuthentificationException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import com.example.ankaservice.ENTITY.Utilisateur;
import com.example.ankaservice.ENUM.StatutUtilisateur;
import com.example.ankaservice.REPOSITORY.MediaPorteFolioRepository;
@Service
public class GestionPorteFolioService {



    private final PorteFolioPrestataireRepository porteFolioPrestataireRepository;

    @Transactional
    public DTOResponsePorteFolioPrestataire creerPorteFolio(
            Long idUtilisateur,
            DTORequestPorteFolioPrestataire renseignement) {

        // 1. Vérifier l'authentification
        if (idUtilisateur == null) {
            throw new AuthentificationException(
                    "Utilisateur non authentifié.");
        }

        // 2. Vérifier l'existence du prestataire
        Prestataire prestataire = prestataireRepository
                .findById(idUtilisateur)
                .orElseThrow(() -> new AccessDeniedException(
                        "Vous ne possédez pas de profil prestataire."));
        // Vérifier le statut du compte
        Utilisateur utilisateur = prestataire.getUtilisateur();

        if (utilisateur.getStatutUtilisateur() != StatutUtilisateur.ACTIF) {
            throw new AccessDeniedException(
                    "Votre compte doit être actif.");
        }

// Vérifier le rôle du prestataire
        boolean possedeRolePrestataire = utilisateur.getRoles()
                .stream()
                .anyMatch(role -> "PRESTATAIRE".equals(role.getNomRole()));

        if (!possedeRolePrestataire) {
            throw new AccessDeniedException(
                    "Vous devez posséder le rôle PRESTATAIRE.");
        }

        // 3. Construire la réalisation
        PorteFolioPrestataire portfolio = new PorteFolioPrestataire();

        portfolio.setTitle(renseignement.getTitle());
        portfolio.setDescription(renseignement.getDescription());
        portfolio.setNbresVues(0);
        portfolio.setDateSuppression(null);
        portfolio.setStatutPorteFolio(StatutPorteFolio.BROUILLON);
        portfolio.setPrestataire(prestataire);

        // 4. Enregistrer dans la base de données
        PorteFolioPrestataire portfolioEnregistre =
                porteFolioPrestataireRepository.save(portfolio);

        // 5. Construire la réponse
        DTOResponsePorteFolioPrestataire reponse =
                new DTOResponsePorteFolioPrestataire();

        reponse.setIdPorteFolio(portfolioEnregistre.getIdPorteFolio());
        reponse.setTitle(portfolioEnregistre.getTitle());
        reponse.setDescription(portfolioEnregistre.getDescription());
        reponse.setNbresVues(portfolioEnregistre.getNbresVues());
        reponse.setDateSuppression(portfolioEnregistre.getDateSuppression());
        reponse.setStatutPorteFolio(portfolioEnregistre.getStatutPorteFolio());
        reponse.setIdPrestataire(prestataire.getIdPrestataire());
        reponse.setMedias(List.of());

        return reponse;
    }
    private final PrestataireRepository prestataireRepository;
    private final MediaPorteFolioRepository mediaPorteFolioRepository;
    private final GestionFichierService gestionFichierService;

    public GestionPorteFolioService(
            PorteFolioPrestataireRepository porteFolioPrestataireRepository,
            PrestataireRepository prestataireRepository,
            MediaPorteFolioRepository mediaPorteFolioRepository,
            GestionFichierService gestionFichierService
    ) {

        this.porteFolioPrestataireRepository = porteFolioPrestataireRepository;
        this.prestataireRepository = prestataireRepository;
        this.mediaPorteFolioRepository = mediaPorteFolioRepository;
        this.gestionFichierService = gestionFichierService;
    }
    private PorteFolioPrestataire verifierProprietairePorteFolio(
            Long idUtilisateur, Long idPorteFolio) {

        if (idUtilisateur == null) {
            throw new AuthentificationException(
                    "Utilisateur non authentifié.");
        }

        PorteFolioPrestataire portfolio = porteFolioPrestataireRepository
                .findById(idPorteFolio)
                .orElseThrow(() -> new AccessDeniedException(
                        "Réalisation introuvable ou accès interdit."));

        if (portfolio.getPrestataire() == null ||
                !idUtilisateur.equals(
                        portfolio.getPrestataire().getIdPrestataire())) {

            throw new AccessDeniedException(
                    "Réalisation introuvable ou accès interdit.");
        }

        if (portfolio.getStatutPorteFolio() == StatutPorteFolio.SUPPRIMEE) {
            throw new AccessDeniedException(
                    "Cette réalisation est supprimée.");
        }
        Utilisateur utilisateur = portfolio.getPrestataire().getUtilisateur();

        if (utilisateur == null ||
                utilisateur.getStatutUtilisateur() != StatutUtilisateur.ACTIF) {

            throw new AccessDeniedException("Votre compte n'est pas actif.");
        }

        boolean possedeRolePrestataire = utilisateur.getRoles()
                .stream()
                .anyMatch(role -> "PRESTATAIRE".equals(role.getNomRole()));

        if (!possedeRolePrestataire) {
            throw new AccessDeniedException("Accès réservé aux prestataires.");
        }

        return portfolio;
    }
    private String enregistrerFichierMedia(
            MultipartFile fichier, String mediaType) throws IOException {

        if ("IMAGE".equals(mediaType)) {
            return gestionFichierService.enregistrerPhotoPortfolio(fichier);
        }

        if ("VIDEO".equals(mediaType)) {
            return gestionFichierService.enregistrerVideoPortfolio(fichier);
        }

        throw new IllegalArgumentException(
                "Type de média non autorisé.");
    }
    @Transactional(rollbackFor = Exception.class)
    public DTOResponseMediaPorteFolio ajouterMedia(
            Long idUtilisateur,
            DTORequestMediaPorteFolio renseignement,
            MultipartFile fichier,
            String mediaType) throws IOException {

        // 1. Vérifier le propriétaire
        PorteFolioPrestataire portfolio =
                verifierProprietairePorteFolio(
                        idUtilisateur, renseignement.getIdPorteFolio());

        // 2. Enregistrer le fichier
        String cheminFichier = enregistrerFichierMedia(fichier, mediaType);

        // 3. Prévoir le nettoyage en cas d'annulation
        programmerNettoyageMedia(cheminFichier);

        // 4. Construire le média
        MediaPorteFolio media = new MediaPorteFolio();

        media.setMediaType(mediaType);
        media.setMediaUrl(cheminFichier);
        media.setOrdre(renseignement.getOrdre());
        media.setPortfolio(portfolio);

        // 5. Enregistrer dans MySQL
        MediaPorteFolio mediaEnregistre =
                mediaPorteFolioRepository.save(media);

        // 6. Construire la réponse
        DTOResponseMediaPorteFolio reponse =
                new DTOResponseMediaPorteFolio();

        reponse.setIdMedia(mediaEnregistre.getIdMedia());
        reponse.setMediaType(mediaEnregistre.getMediaType());
        reponse.setMediaUrl(mediaEnregistre.getMediaUrl());
        reponse.setOrdre(mediaEnregistre.getOrdre());
        reponse.setIdPorteFolio(portfolio.getIdPorteFolio());

        return reponse;
    }
    private void programmerNettoyageMedia(String cheminFichier) {

        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {

                    @Override
                    public void afterCompletion(int status) {

                        if (status == STATUS_ROLLED_BACK) {

                            try {
                                gestionFichierService.supprimerFichier(cheminFichier);
                            } catch (IOException | RuntimeException e) {

                                System.getLogger(GestionPorteFolioService.class.getName())
                                        .log(System.Logger.Level.WARNING,
                                                "Impossible de nettoyer le média.", e);
                            }
                        }
                    }
                });
    }
    @Transactional
    public void publierPorteFolio(
            Long idUtilisateur,
            Long idPorteFolio) {

        // 1. Vérifier le propriétaire de la réalisation
        PorteFolioPrestataire portfolio =
                verifierProprietairePorteFolio(
                        idUtilisateur, idPorteFolio);

        // 2. Vérifier le statut du prestataire
        if (portfolio.getPrestataire().getStatutVerification()
                != StatutVerificationProfil.VALIDE) {

            throw new PublicationPorteFolioException(
                    "Votre profil prestataire doit être validé.");
        }

        // 3. Vérifier le statut de la réalisation
        if (portfolio.getStatutPorteFolio()
                != StatutPorteFolio.BROUILLON) {

            throw new PublicationPorteFolioException(
                    "Seule une réalisation en brouillon peut être publiée.");
        }

        // 4. Vérifier la présence d'au moins un média
        if (!mediaPorteFolioRepository
                .existsByPortfolio_IdPorteFolio(idPorteFolio)) {

            throw new PublicationPorteFolioException(
                    "Ajoutez au moins un média avant de publier.");
        }

        // 5. Publier la réalisation
        portfolio.setStatutPorteFolio(StatutPorteFolio.PUBLIEE);
    }
}