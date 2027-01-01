package com.example.ankaservice.REPOSITORY;

import com.example.ankaservice.ENTITY.Demande;
import com.example.ankaservice.ENUM.StatutDemande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DemandeRepository extends JpaRepository<Demande, Long> {

    boolean existsByUtilisateur_IdUtilisateurAndPrestataire_IdPrestataireAndService_IdServiceAndStatutDemande(
            Long idUtilisateur,
            Long idPrestataire,
            Long idService,
            StatutDemande statutDemande
    );

}
