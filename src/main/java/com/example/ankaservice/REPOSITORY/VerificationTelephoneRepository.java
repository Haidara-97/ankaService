package com.example.ankaservice.REPOSITORY;

import com.example.ankaservice.ENTITY.VerificationTelephone;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface VerificationTelephoneRepository
        extends JpaRepository<VerificationTelephone, Long> {

    List<VerificationTelephone> findByUtilisateur_IdUtilisateur(Long idUtilisateur);

    List<VerificationTelephone> findByUtilisateur_IdUtilisateurAndUtiliseFalseAndInvalideFalse(
            Long idUtilisateur
    );

    List<VerificationTelephone> findByUtilisateur_IdUtilisateurAndUtiliseFalseAndInvalideFalseAndDateExpirationAfter(
            Long idUtilisateur,
            LocalDateTime dateActuelle
    );

    Optional<VerificationTelephone> findTopByUtilisateur_IdUtilisateurOrderByDateCreationDesc(
            Long idUtilisateur
    );
}
