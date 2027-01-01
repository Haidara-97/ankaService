package com.example.ankaservice.SERVICE;

import com.example.ankaservice.DTO.Request.DTORequestDemande;
import com.example.ankaservice.DTO.Response.DTOResponseDemande;
import com.example.ankaservice.ENTITY.Demande;
import com.example.ankaservice.ENTITY.Discussion;
import com.example.ankaservice.ENTITY.Prestataire;
import com.example.ankaservice.ENTITY.Prestation;
import com.example.ankaservice.ENTITY.ServicePrestataire;
import com.example.ankaservice.ENTITY.ServicePropose;
import com.example.ankaservice.ENTITY.SessionDiscussion;
import com.example.ankaservice.ENTITY.Utilisateur;
import com.example.ankaservice.ENUM.*;
import com.example.ankaservice.EXCEPTION.DemandeException;
import com.example.ankaservice.REPOSITORY.DemandeRepository;
import com.example.ankaservice.REPOSITORY.DiscussionRepository;
import com.example.ankaservice.REPOSITORY.PrestataireRepository;
import com.example.ankaservice.REPOSITORY.PrestationRepository;
import com.example.ankaservice.REPOSITORY.ServicePrestataireRepository;
import com.example.ankaservice.REPOSITORY.ServiceRepository;
import com.example.ankaservice.REPOSITORY.SessionDiscussionRepository;
import com.example.ankaservice.REPOSITORY.UtilisateurRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class DemandeService {

    private final DemandeRepository demandeRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final ServiceRepository serviceRepository;
    private final PrestataireRepository prestataireRepository;
    private final ServicePrestataireRepository servicePrestataireRepository;
    private final PrestationRepository prestationRepository;
    private final DiscussionRepository discussionRepository;
    private final SessionDiscussionRepository sessionDiscussionRepository;
    private final NotificationService notificationService;

    public DemandeService(
            DemandeRepository demandeRepository,
            UtilisateurRepository utilisateurRepository,
            ServiceRepository serviceRepository,
            PrestataireRepository prestataireRepository,
            ServicePrestataireRepository servicePrestataireRepository,
            PrestationRepository prestationRepository,
            DiscussionRepository discussionRepository,
            SessionDiscussionRepository sessionDiscussionRepository,
            NotificationService notificationService
    ) {
        this.demandeRepository = demandeRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.serviceRepository = serviceRepository;
        this.prestataireRepository = prestataireRepository;
        this.servicePrestataireRepository = servicePrestataireRepository;
        this.prestationRepository = prestationRepository;
        this.discussionRepository = discussionRepository;
        this.sessionDiscussionRepository = sessionDiscussionRepository;
        this.notificationService = notificationService;
    }

    @Transactional(rollbackFor = Exception.class)
    public DTOResponseDemande creerDemande(
            Long idUtilisateur,
            DTORequestDemande renseignement
    ) {
        Utilisateur utilisateur = verifierUtilisateurEligible(idUtilisateur);
        ServicePropose service = rechercherService(renseignement.getServiceId());
        Prestataire prestataire = rechercherPrestataireEligible(renseignement.getPrestataireId());

        verifierQueLePrestataireProposeLeService(service, prestataire);
        verifierQueLaDemandeNestPasAdresseeASoiMeme(utilisateur, prestataire);
        verifierDateSouhaitee(renseignement.getDateRealisationSouhaite());
        verifierAbsenceDemandeEnAttente(utilisateur, prestataire, service);

        Demande demande = new Demande();
        demande.setDescription(renseignement.getDescriptionDemande());
        demande.setUtilisateur(utilisateur);
        demande.setService(service);
        demande.setPrestataire(prestataire);
        demande.setDateRealisationSouhaite(renseignement.getDateRealisationSouhaite());
        demande.setStatutDemande(StatutDemande.EN_ATTENTE);

        Demande demandeEnregistree = demandeRepository.saveAndFlush(demande);

        notificationService.envoyerNotification(
                TypeNotification.DEMANDE_SERVICE,
                demandeEnregistree.getPrestataire().getUtilisateur(),
                Map.of(
                        "client",
                        obtenirNomComplet(demandeEnregistree.getUtilisateur())
                )
        );

        return construireReponse(demandeEnregistree);
    }

    @Transactional(rollbackFor = Exception.class)
    public DTOResponseDemande rejeterDemande(Long idUtilisateur, Long idDemande) {
        verifierCompteActif(idUtilisateur);
        Demande demande = rechercherDemande(idDemande);
        verifierPrestataireDestinataire(
                idUtilisateur,
                demande,
                "Seul le prestataire destinataire peut rejeter cette demande."
        );
        verifierDemandeEnAttente(demande, "Seule une demande en attente peut être rejetée.");

        demande.setStatutDemande(StatutDemande.REJETEE);
        Demande demandeEnregistree = demandeRepository.save(demande);

        notificationService.envoyerNotification(
                TypeNotification.DEMANDE_REJETEE,
                demandeEnregistree.getUtilisateur(),
                Map.of(
                        "prestataire",
                        obtenirNomComplet(demandeEnregistree.getPrestataire().getUtilisateur())
                )
        );

        return construireReponse(demandeEnregistree);
    }

    @Transactional(rollbackFor = Exception.class)
    public DTOResponseDemande accepterDemande(Long idUtilisateur, Long idDemande) {
        verifierCompteActif(idUtilisateur);
        Demande demande = rechercherDemande(idDemande);
        verifierPrestataireDestinataire(
                idUtilisateur,
                demande,
                "Seul le prestataire destinataire peut accepter cette demande."
        );
        verifierDemandeEnAttente(demande, "Seule une demande en attente peut être acceptée.");

        Prestation prestation = creerPrestation(demande);
        Discussion discussion = obtenirOuCreerDiscussion(
                demande.getUtilisateur(),
                demande.getPrestataire()
        );
        creerSession(discussion, prestation);

        demande.setStatutDemande(StatutDemande.ACCEPTEE);
        demande.setPrestation(prestation);
        Demande demandeEnregistree = demandeRepository.save(demande);

        notificationService.envoyerNotification(
                TypeNotification.DEMANDE_ACCEPTEE,
                demandeEnregistree.getUtilisateur(),
                Map.of(
                        "prestataire",
                        obtenirNomComplet(demandeEnregistree.getPrestataire().getUtilisateur())
                )
        );

        return construireReponse(demandeEnregistree);
    }

    @Transactional(rollbackFor = Exception.class)
    public DTOResponseDemande annulerDemande(Long idUtilisateur, Long idDemande) {
        verifierCompteActif(idUtilisateur);
        Demande demande = rechercherDemande(idDemande);
        verifierAuteurDemande(idUtilisateur, demande);
        verifierDemandeEnAttente(demande, "Seule une demande en attente peut être annulée.");

        demande.setStatutDemande(StatutDemande.ANNULEE);
        Demande demandeEnregistree = demandeRepository.save(demande);

        notificationService.envoyerNotification(
                TypeNotification.DEMANDE_ANNULEE,
                demandeEnregistree.getPrestataire().getUtilisateur(),
                Map.of(
                        "client",
                        obtenirNomComplet(demandeEnregistree.getUtilisateur())
                )
        );

        return construireReponse(demandeEnregistree);
    }

    private Utilisateur verifierUtilisateurEligible(Long idUtilisateur) {
        if (idUtilisateur == null) {
            throw new DemandeException("Utilisateur non authentifié.");
        }

        Utilisateur utilisateur = utilisateurRepository.findById(idUtilisateur)
                .orElseThrow(() -> new DemandeException("Utilisateur introuvable."));

        if (utilisateur.getStatutUtilisateur() != StatutUtilisateur.ACTIF) {
            throw new DemandeException("Votre compte n'est pas actif.");
        }

        if (!utilisateur.isTelephoneVerifie()) {
            throw new DemandeException(
                    "Votre numéro de téléphone doit être vérifié avant d'envoyer une demande."
            );
        }

        return utilisateur;
    }

    private ServicePropose rechercherService(Long idService) {

        ServicePropose service = serviceRepository.findById(idService)
                .orElseThrow(() -> new DemandeException(
                        "Le service sélectionné n'existe pas."
                ));

        if (service.getStatutServicePropose() != StatutServicePropose.ACTIVE) {
            throw new DemandeException(
                    "Ce service n'est actuellement pas disponible."
            );
        }

        return service;
    }

    private Prestataire rechercherPrestataireEligible(Long idPrestataire) {
        Prestataire prestataire = prestataireRepository.findById(idPrestataire)
                .orElseThrow(() -> new DemandeException(
                        "Le prestataire sélectionné n'existe pas."
                ));

        if (prestataire.getUtilisateur().getStatutUtilisateur()
                != StatutUtilisateur.ACTIF) {
            throw new DemandeException(
                    "Ce prestataire ne peut actuellement pas recevoir de demandes."
            );
        }

        if (prestataire.getStatutVerification() != StatutVerificationProfil.VALIDE) {
            throw new DemandeException("Ce prestataire n'est pas validé.");
        }

        if (prestataire.getDisponibilite() != Disponibilite.DISPONIBLE) {
            throw new DemandeException("Ce prestataire est indisponible.");
        }

        return prestataire;
    }

    private void verifierQueLePrestataireProposeLeService(
            ServicePropose service,
            Prestataire prestataire
    ) {
        ServicePrestataire lien = servicePrestataireRepository
                .trouverParServiceEtPrestataire(
                        service.getIdService(),
                        prestataire.getIdPrestataire()
                )
                .orElseThrow(() -> new DemandeException(
                        "Ce prestataire ne propose pas ce service."
                ));

        if (lien.getStatutServicePrestataire() != StatutServicePrestataire.ACTIF) {
            throw new DemandeException(
                    "Ce service n'est plus proposé par ce prestataire."
            );
        }
    }

    private void verifierQueLaDemandeNestPasAdresseeASoiMeme(
            Utilisateur utilisateur,
            Prestataire prestataire
    ) {
        if (utilisateur.getIdUtilisateur().equals(prestataire.getIdPrestataire())) {
            throw new DemandeException(
                    "Vous ne pouvez pas envoyer une demande à votre propre profil."
            );
        }
    }

    private void verifierDateSouhaitee(LocalDate dateRealisationSouhaite) {

        if (dateRealisationSouhaite == null) {
            throw new DemandeException(
                    "La date de réalisation souhaitée est obligatoire."
            );
        }

        if (dateRealisationSouhaite.isBefore(LocalDate.now())) {
            throw new DemandeException(
                    "La date souhaitée ne peut pas être antérieure à aujourd'hui."
            );
        }
    }

    private void verifierAbsenceDemandeEnAttente(
            Utilisateur utilisateur,
            Prestataire prestataire,
            ServicePropose service
    ) {
        boolean demandeEnAttente =
                demandeRepository
                        .existsByUtilisateur_IdUtilisateurAndPrestataire_IdPrestataireAndService_IdServiceAndStatutDemande(
                                utilisateur.getIdUtilisateur(),
                                prestataire.getIdPrestataire(),
                                service.getIdService(),
                                StatutDemande.EN_ATTENTE
                        );

        if (demandeEnAttente) {
            throw new DemandeException(
                    "Vous avez déjà une demande en attente pour ce service auprès de ce prestataire."
            );
        }
    }

    private void verifierCompteActif(Long idUtilisateur) {
        if (idUtilisateur == null) {
            throw new DemandeException("Utilisateur non authentifié.");
        }

        Utilisateur utilisateur = utilisateurRepository.findById(idUtilisateur)
                .orElseThrow(() -> new DemandeException("Utilisateur introuvable."));

        if (utilisateur.getStatutUtilisateur() != StatutUtilisateur.ACTIF) {
            throw new DemandeException("Votre compte n'est pas actif.");
        }
    }

    private Demande rechercherDemande(Long idDemande) {
        return demandeRepository.findById(idDemande)
                .orElseThrow(() -> new DemandeException("La demande est introuvable."));
    }

    private void verifierPrestataireDestinataire(
            Long idUtilisateur,
            Demande demande,
            String message
    ) {
        if (!idUtilisateur.equals(demande.getPrestataire().getIdPrestataire())) {
            throw new DemandeException(message);
        }
    }

    private void verifierAuteurDemande(Long idUtilisateur, Demande demande) {
        if (!idUtilisateur.equals(demande.getUtilisateur().getIdUtilisateur())) {
            throw new DemandeException(
                    "Seul l'utilisateur qui a envoyé la demande peut l'annuler."
            );
        }
    }

    private void verifierDemandeEnAttente(Demande demande, String message) {
        if (demande.getStatutDemande() != StatutDemande.EN_ATTENTE) {
            throw new DemandeException(message);
        }
    }

    private Prestation creerPrestation(Demande demande) {
        Prestation prestation = new Prestation();
        prestation.setStatutPrestation(StatutPrestation.EN_ATTENTE_DEVIS);
        prestation.setDemandes(demande);
        return prestationRepository.saveAndFlush(prestation);
    }

    private Discussion obtenirOuCreerDiscussion(Utilisateur utilisateur, Prestataire prestataire) {
        List<Discussion> discussions = discussionRepository.trouverParUtilisateurEtPrestataire(
                utilisateur.getIdUtilisateur(),
                prestataire.getIdPrestataire()
        );

        if (!discussions.isEmpty()) {
            Discussion discussion = discussions.get(0);
            if (discussion.getStatutDiscussion() == StatutDiscussion.SUSPENDU) {
                discussion.setStatutDiscussion(StatutDiscussion.ACTIVE);
                return discussionRepository.save(discussion);
            }
            return discussion;
        }

        Discussion discussion = new Discussion();
        discussion.setStatutDiscussion(StatutDiscussion.ACTIVE);
        discussion.setUtilisateur(utilisateur);
        discussion.setPrestataire(prestataire);
        return discussionRepository.saveAndFlush(discussion);
    }

    private void creerSession(Discussion discussion, Prestation prestation) {
        SessionDiscussion session = new SessionDiscussion();
        session.setStartDate(LocalDateTime.now());
        session.setStatutSession(StatutSession.ENCOURS);
        session.setDiscussion(discussion);
        session.setPrestation(prestation);
        sessionDiscussionRepository.save(session);
        prestation.setSession(session);
    }


    private DTOResponseDemande construireReponse(Demande demande) {
        DTOResponseDemande reponse = new DTOResponseDemande();
        reponse.setIdDemande(demande.getIdDemande());
        reponse.setDescriptionDemande(demande.getDescription());
        reponse.setUtilisateurId(demande.getUtilisateur().getIdUtilisateur());
        reponse.setServiceId(demande.getService().getIdService());
        reponse.setPrestataireId(demande.getPrestataire().getIdPrestataire());
        reponse.setDateRealisationSouhaite(demande.getDateRealisationSouhaite());
        reponse.setDateEnvoie(demande.getDateEnvoie());
        reponse.setStatutDemande(demande.getStatutDemande());

        if (demande.getPrestation() != null) {
            reponse.setPrestationId(demande.getPrestation().getIdPrestation());
        }

        return reponse;
    }

    private String obtenirNomComplet(Utilisateur utilisateur) {
        return utilisateur.getPrenom() + " " + utilisateur.getNom();
    }

}
