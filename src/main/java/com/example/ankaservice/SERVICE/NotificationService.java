
package com.example.ankaservice.SERVICE;

import com.example.ankaservice.ENTITY.Notification;
import com.example.ankaservice.ENTITY.NotificationUtilisateur;
import com.example.ankaservice.ENUM.TypeNotification;
import com.example.ankaservice.REPOSITORY.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.ankaservice.REPOSITORY.NotificationUtilisateurRepository;
import com.example.ankaservice.ENTITY.Utilisateur;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class NotificationService implements ApplicationRunner {

    private final NotificationRepository notificationRepository;
    private final NotificationUtilisateurRepository notificationUtilisateurRepository;

    @Override
    @Transactional
    public void run(ApplicationArguments args) {

        creerModele(
                TypeNotification.DEMANDE_SERVICE,
                "Nouvelle demande de service",
                "Vous avez reçu une nouvelle demande de service de {client}."
        );

        creerModele(
                TypeNotification.DEMANDE_ACCEPTEE,
                "Demande acceptée",
                "Votre demande auprès du prestataire {prestataire} a été acceptée."
        );

        creerModele(
                TypeNotification.DEMANDE_REJETEE,
                "Demande rejetée",
                "Votre demande auprès du prestataire {prestataire} a été rejetée."
        );

        creerModele(
                TypeNotification.DEMANDE_ANNULEE,
                "Demande annulée",
                "{client} a annulé sa demande de service."
        );

        creerModele(
                TypeNotification.DEVIS_RECU,
                "Nouveau devis reçu",
                "Vous avez reçu un devis de {prestataire} d'un montant de {montant}."
        );

        creerModele(
                TypeNotification.REVISION_DEVIS,
                "Révision du devis",
                "{prestataire} a envoyé une nouvelle version du devis."
        );

        creerModele(
                TypeNotification.PAIEMENT_RECU,
                "Paiement reçu",
                "Vous venez de recevoir un paiement de {montant}  pour votre prestation."
        );

        creerModele(
                TypeNotification.PAIEMENT_EFFECTUE,
                "Paiement effectué",
                "Votre paiement de {montant} a été effectué avec succès."
        );

        creerModele(
                TypeNotification.NOUVEAU_MESSAGE,
                "Nouveau message",
                "Vous avez reçu un nouveau message de {expediteur}."
        );

        creerModele(
                TypeNotification.PRESTATION_TERMINEE,
                "Prestation terminée",
                "La prestation avec {prestataire} est terminée."
        );

        creerModele(
                TypeNotification.NOUVEL_AVIS,
                "Nouvel avis",
                "{client} a laissé un nouvel avis sur votre prestation."
        );

        creerModele(
                TypeNotification.RECLAMMATION,
                "Nouvelle réclamation",
                "Une nouvelle réclamation a été enregistrée concernant la prestation {prestation}."
        );

        creerModele(
                TypeNotification.VALIDATION_PRESTATAIRE,
                "Profil prestataire validé",
                "Félicitations ! Votre profil prestataire a été validé."
        );

        creerModele(
                TypeNotification.REJET_PRESTATAIRE,
                "Profil prestataire rejeté",
                "Votre demande de validation prestataire a été rejetée. Motif : {motif}."
        );
    }

    private void creerModele(
            TypeNotification type,
            String titre,
            String contenu
    ) {

        if (notificationRepository.existsByTypeNotification(type)) {
            return;
        }

        Notification notification = new Notification();
        notification.setTypeNotification(type);
        notification.setTitreNotification(titre);
        notification.setContenuNotification(contenu);

        notificationRepository.save(notification);
    }

    @Transactional
    public void envoyerNotification(
            TypeNotification type,
            Utilisateur utilisateur,
            Map<String, String> variables
    ) {

        Notification modele = notificationRepository
                .findByTypeNotification(type)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Aucun modèle trouvé pour le type : " + type
                ));

        String titrePersonnalise = modele.getTitreNotification();
        String contenuPersonnalise = modele.getContenuNotification();

        for (Map.Entry<String, String> variable : variables.entrySet()) {

            String emplacement = "{" + variable.getKey() + "}";
            String valeur = variable.getValue() != null
                    ? variable.getValue()
                    : "";

            titrePersonnalise = titrePersonnalise.replace(emplacement, valeur);
            contenuPersonnalise = contenuPersonnalise.replace(emplacement, valeur);
        }

        NotificationUtilisateur notificationUtilisateur = new NotificationUtilisateur();

        notificationUtilisateur.setNotification(modele);
        notificationUtilisateur.setUtilisateur(utilisateur);
        notificationUtilisateur.setTitreAffiche(titrePersonnalise);
        notificationUtilisateur.setContenuAffiche(contenuPersonnalise);
        notificationUtilisateur.setEstLu(false);

        notificationUtilisateurRepository.save(notificationUtilisateur);
    }

}
