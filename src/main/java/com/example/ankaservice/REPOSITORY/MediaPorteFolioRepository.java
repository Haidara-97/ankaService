package com.example.ankaservice.REPOSITORY;

import com.example.ankaservice.ENTITY.MediaPorteFolio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MediaPorteFolioRepository
        extends JpaRepository<MediaPorteFolio, Long> {
    boolean existsByPortfolio_IdPorteFolio(Long idPorteFolio);
}