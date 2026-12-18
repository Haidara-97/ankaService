package com.example.ankaservice.SERVICE;

import com.example.ankaservice.DTO.Request.DTORequestPrestataire;
import com.example.ankaservice.DTO.Request.DTORequestServicePrestataire;
import com.example.ankaservice.DTO.Request.DTORequestZoneService;
import com.example.ankaservice.DTO.Response.DTOResponsePrestataire;
import com.example.ankaservice.DTO.Response.DTOResponseServicePrestataire;
import com.example.ankaservice.DTO.Response.DTOResponseZoneService;
import com.example.ankaservice.ENTITY.*;
import com.example.ankaservice.REPOSITORY.*;
import com.example.ankaservice.ENUM.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import com.example.ankaservice.ENTITY.ServicePropose;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GestionProfilPrestataireService {

    private final UtilisateurRepository utilisateurRepository;
    private final PrestataireRepository prestataireRepository;
    private final RoleRepository roleRepository;
    private final ServiceRepository serviceRepository;
    private final VilleRepository villeRepository;
    private final GestionFichierService gestionFichierService;
    private final ZoneDeServiceRepository zoneDeServiceRepository;
    private final ServicePrestataireRepository servicePrestataireRepository;

    public GestionProfilPrestataireService(
            UtilisateurRepository utilisateurRepository,
            PrestataireRepository prestataireRepository,
            RoleRepository roleRepository,
            ServiceRepository serviceRepository,
            VilleRepository villeRepository,
            GestionFichierService gestionFichierService,
            ZoneDeServiceRepository zoneDeServiceRepository,
            ServicePrestataireRepository servicePrestataireRepository) {

        this.utilisateurRepository = utilisateurRepository;
        this.prestataireRepository = prestataireRepository;
        this.roleRepository = roleRepository;
        this.serviceRepository = serviceRepository;
        this.villeRepository = villeRepository;
        this.gestionFichierService = gestionFichierService;
        this.zoneDeServiceRepository = zoneDeServiceRepository;
        this.servicePrestataireRepository = servicePrestataireRepository;
    }


    private Utilisateur verifierUtilisateurEligible(Long idUtilisateur) {

        if (idUtilisateur == null) {
            throw new IllegalArgumentException(
                    "Utilisateur non authentifié."
            );
        }

        Utilisateur utilisateur = utilisateurRepository
                .trouverParIdAvecVerrou(idUtilisateur)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Utilisateur introuvable."
                ));

        if (utilisateur.getStatutUtilisateur() == StatutUtilisateur.BLOQUE) {
            throw new IllegalArgumentException(
                    "Votre compte est bloqué."
            );
        }

        boolean possedeRoleSimple = utilisateur.getRoles()
                .stream()
                .anyMatch(role -> role.getNomRole()
                        .equals("UTILISATEUR_SIMPLE"));

        if (!possedeRoleSimple) {
            throw new IllegalArgumentException(
                    "Seul un utilisateur simple peut créer un profil prestataire."
            );
        }

        if (prestataireRepository.existsById(idUtilisateur)) {
            throw new IllegalArgumentException(
                    "Vous possédez déjà un profil prestataire."
            );
        }

        return utilisateur;
    }

    private ServicePropose verifierService(Long idService) {

        if (idService == null) {
            throw new IllegalArgumentException(
                    "L'identifiant du service est obligatoire."
            );
        }

        return serviceRepository.findById(idService)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Le service avec l'identifiant " + idService
                                + " n'existe pas."
                ));
    }


    private Ville verifierVille(Long idVille) {

        if (idVille == null) {
            throw new IllegalArgumentException(
                    "L'identifiant de la ville est obligatoire."
            );
        }

        return villeRepository.findById(idVille)
                .orElseThrow(() -> new IllegalArgumentException(
                        "La ville avec l'identifiant " + idVille
                                + " n'existe pas."
                ));
    }


    private ZoneDeService creerZoneDeService(
            DTORequestZoneService renseignement,
            Prestataire prestataire) {

        ZoneDeService zone = new ZoneDeService();

        zone.setNomZone(renseignement.getNomZone());
        zone.setLatitude(renseignement.getLatitude());
        zone.setLongitude(renseignement.getLongitude());
        zone.setRayonKm(renseignement.getRayonKm());

        Ville ville = verifierVille(renseignement.getIdVille());
        zone.setVille(ville);

        zone.setPrestataire(prestataire);

        return zone;
    }


    private ServicePrestataire creerServicePrestataire(
            DTORequestServicePrestataire renseignement,
            Prestataire prestataire) {

        ServicePrestataire servicePrestataire = new ServicePrestataire();

        ServicePropose service = verifierService(renseignement.getIdService());

        servicePrestataire.setService(service);
        servicePrestataire.setPrestataire(prestataire);
        servicePrestataire.setMontantDeBase(renseignement.getMontantDeBase());

        servicePrestataire.setStatutServicePrestataire(
                StatutServicePrestataire.ACTIF
        );

        return servicePrestataire;
    }


    private Prestataire creerProfilPrestataire(
            DTORequestPrestataire renseignement,
            Utilisateur utilisateur,
            String cheminPieceIdentite) {

        Prestataire prestataire = new Prestataire();

        prestataire.setUtilisateur(utilisateur);
        prestataire.setDescription(renseignement.getDescription());
        prestataire.setAnneeExperience(renseignement.getAnneeExperience());

        prestataire.setTypePieceIdentite(
                renseignement.getTypePieceIdentite()
        );

        prestataire.setCheminPieceIdentite(cheminPieceIdentite);

        prestataire.setStatutVerification(
                StatutVerificationProfil.EN_ATTENTE
        );

        prestataire.setDisponibilite(Disponibilite.DISPONIBLE);

        prestataire.setNoteMoyenne(0.0);

        // Synchroniser les deux côtés de la relation
        utilisateur.setPrestataire(prestataire);

        return prestataire;
    }

    @Transactional(rollbackFor = Exception.class)
    public DTOResponsePrestataire creerProfilPrestataire(
            Long idUtilisateur,
            DTORequestPrestataire renseignement,
            MultipartFile pieceIdentite) throws IOException {

        // 1. Vérifier que l'utilisateur peut créer un profil prestataire
        Utilisateur utilisateur = verifierUtilisateurEligible(idUtilisateur);

// 2. Récupérer le rôle PRESTATAIRE
        Role rolePrestataire = roleRepository.findByNomRole("PRESTATAIRE")
                .orElseThrow(() -> new IllegalArgumentException(
                        "Le rôle PRESTATAIRE n'existe pas."
                ));

// 3. Ajouter le rôle sans supprimer les rôles existants
        utilisateur.getRoles().add(rolePrestataire);

// 4. Changer le mode actif
        utilisateur.setModeActif(ModeActif.PRESTATAIRE);

        // 5. Vérifier la pièce d'identité
        if (pieceIdentite == null || pieceIdentite.isEmpty()) {
            throw new IllegalArgumentException(
                    "La pièce d'identité est obligatoire."
            );
        }

        // 6. Construire le profil du prestataire
        Prestataire prestataire = creerProfilPrestataire(
                renseignement,
                utilisateur,
                null
        );

        // 7. Préparer les zones de service
        List<ZoneDeService> zones = renseignement.getServiceZones()
                .stream()
                .map(zone -> creerZoneDeService(zone, prestataire))
                .toList();

        // 8. Préparer les services proposés
        List<ServicePrestataire> services = renseignement.getServicesProposes()
                .stream()
                .map(service -> creerServicePrestataire(service, prestataire))
                .toList();

        // Chemin du fichier enregistré
        String cheminPieceIdentite = null;

        try {

            // 9. Enregistrer la pièce d'identité
            cheminPieceIdentite =
                    gestionFichierService.enregistrerDocumentPrestataire(pieceIdentite);

            prestataire.setCheminPieceIdentite(cheminPieceIdentite);

            // 10. Enregistrer le profil
            prestataireRepository.save(prestataire);

            // 11. Enregistrer les zones
            zoneDeServiceRepository.saveAll(zones);

            // 12. Enregistrer les services
            servicePrestataireRepository.saveAll(services);

            // 13. Sauvegarder les modifications de l'utilisateur
            utilisateurRepository.save(utilisateur);

            // 14. Retourner la réponse
            return convertirPrestataire(prestataire, services, zones);

        } catch (IOException | RuntimeException e) {

            // Supprimer le fichier si une erreur survient
            if (cheminPieceIdentite != null) {
                try {
                    gestionFichierService.supprimerFichier(cheminPieceIdentite);
                } catch (IOException erreurSuppression) {
                    e.addSuppressed(erreurSuppression);
                }
            }

            throw e;
        }
    }

    private DTOResponseServicePrestataire convertirServicePrestataire(
            ServicePrestataire servicePrestataire) {

        DTOResponseServicePrestataire reponse =
                new DTOResponseServicePrestataire();

        reponse.setIdServicePrestataire(
                servicePrestataire.getIdServicePrestataire());

        reponse.setMontantDeBase(
                servicePrestataire.getMontantDeBase());

        reponse.setStatutServicePrestataire(
                servicePrestataire.getStatutServicePrestataire());

        reponse.setIdService(
                servicePrestataire.getService().getIdService());

        reponse.setNomService(
                servicePrestataire.getService().getNomService());

        reponse.setIdPrestataire(
                servicePrestataire.getPrestataire().getIdPrestataire());

        reponse.setNomPrestataire(
                servicePrestataire.getPrestataire()
                        .getUtilisateur().getNom());

        reponse.setPrenomPrestataire(
                servicePrestataire.getPrestataire()
                        .getUtilisateur().getPrenom());

        return reponse;
    }

    private DTOResponseZoneService convertirZoneService(
            ZoneDeService zone) {

        DTOResponseZoneService reponse = new DTOResponseZoneService();

        reponse.setIdZone(zone.getIdZone());
        reponse.setNomZone(zone.getNomZone());
        reponse.setLatitude(zone.getLatitude());
        reponse.setLongitude(zone.getLongitude());
        reponse.setRayonKm(zone.getRayonKm());

        reponse.setIdVille(zone.getVille().getIdVille());
        reponse.setNomVille(zone.getVille().getNomVille());

        return reponse;
    }

    private DTOResponsePrestataire convertirPrestataire(
            Prestataire prestataire,
            List<ServicePrestataire> services,
            List<ZoneDeService> zones) {

        DTOResponsePrestataire reponse = new DTOResponsePrestataire();

        reponse.setIdPrestataire(prestataire.getIdPrestataire());
        reponse.setDescription(prestataire.getDescription());
        reponse.setAnneeExperience(prestataire.getAnneeExperience());
        reponse.setDisponibilite(prestataire.getDisponibilite());

        reponse.setTypePieceIdentite(prestataire.getTypePieceIdentite());
        reponse.setStatutVerification(prestataire.getStatutVerification());
        reponse.setMotifRejet(prestataire.getMotifRejet());
        reponse.setNoteMoyenne(prestataire.getNoteMoyenne());

        Utilisateur utilisateur = prestataire.getUtilisateur();

        reponse.setIdUtilisateur(utilisateur.getIdUtilisateur());
        reponse.setNomUtilisateur(utilisateur.getNom());
        reponse.setPrenomUtilisateur(utilisateur.getPrenom());
        reponse.setPhotoProfil(utilisateur.getPhotoProfil());

        reponse.setServicesProposes(
                services.stream()
                        .map(this::convertirServicePrestataire)
                        .collect(Collectors.toSet())
        );

        reponse.setServiceZones(
                zones.stream()
                        .map(this::convertirZoneService)
                        .toList()
        );

        return reponse;
    }



}
