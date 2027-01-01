package com.example.ankaservice.REPOSITORY;

import com.example.ankaservice.ENTITY.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {

    Optional<Utilisateur> findByNumeroTelephoneOrEmail(
            String numeroTelephone,
            String email
    );

    boolean existsByNumeroTelephone(String numeroTelephone);

    boolean existsByEmail(String email);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT u FROM Utilisateur u WHERE u.idUtilisateur = :id")
    Optional<Utilisateur> trouverParIdAvecVerrou(@Param("id") Long idUtilisateur);

    @Query("""
       SELECT DISTINCT u
       FROM Utilisateur u
       LEFT JOIN FETCH u.roles
       WHERE u.idUtilisateur = :id
       """)
    Optional<Utilisateur> trouverParIdAvecRoles(@Param("id") Long idUtilisateur);

    boolean existsByRoles_NomRole(String nomRole);

}
