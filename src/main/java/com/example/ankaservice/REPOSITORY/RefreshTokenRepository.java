package com.example.ankaservice.REPOSITORY;

import com.example.ankaservice.ENTITY.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByTokenHash(String tokenHash);

    List<RefreshToken> findAllByTokenFamily(String tokenFamily);

    List<RefreshToken> findAllByTokenFamilyAndEstRevoqueFalse(String tokenFamily);

    // Cette méthode perùet de retrouver les refresh tokens encore valides d'une famille, en tenant compte de leur date d'expiration.

    List<RefreshToken> findAllByTokenFamilyAndEstRevoqueFalseAndDateExpirationAfter(
            String tokenFamily,
            LocalDateTime maintenant
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT r FROM RefreshToken r WHERE r.tokenHash = :tokenHash")
    Optional<RefreshToken> findByTokenHashWithLock(
            @Param("tokenHash") String tokenHash
    );

}
