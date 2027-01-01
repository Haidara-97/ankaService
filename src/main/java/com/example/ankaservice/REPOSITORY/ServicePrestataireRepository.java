package com.example.ankaservice.REPOSITORY;

import com.example.ankaservice.ENTITY.ServicePrestataire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ServicePrestataireRepository extends JpaRepository<ServicePrestataire, Long> {

    @Query("""
            SELECT sp
            FROM ServicePrestataire sp
            WHERE sp.service.idService = :idService
              AND sp.prestataire.idPrestataire = :idPrestataire
            """)
    Optional<ServicePrestataire> trouverParServiceEtPrestataire(
            @Param("idService") Long idService,
            @Param("idPrestataire") Long idPrestataire
    );
}
