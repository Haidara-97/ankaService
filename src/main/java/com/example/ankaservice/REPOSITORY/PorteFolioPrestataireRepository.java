package com.example.ankaservice.REPOSITORY;

import com.example.ankaservice.ENTITY.PorteFolioPrestataire;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PorteFolioPrestataireRepository
        extends JpaRepository<PorteFolioPrestataire, Long> {
}