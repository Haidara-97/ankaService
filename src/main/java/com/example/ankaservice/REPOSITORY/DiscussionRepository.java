package com.example.ankaservice.REPOSITORY;

import com.example.ankaservice.ENTITY.Discussion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DiscussionRepository extends JpaRepository<Discussion, Long> {

    @Query("""
            SELECT d
            FROM Discussion d
            WHERE d.utilisateur.idUtilisateur = :idUtilisateur
              AND d.prestataire.idPrestataire = :idPrestataire
            ORDER BY d.idDiscussion ASC
            """)
    List<Discussion> trouverParUtilisateurEtPrestataire(
            @Param("idUtilisateur") Long idUtilisateur,
            @Param("idPrestataire") Long idPrestataire
    );
}
