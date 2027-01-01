package com.example.ankaservice.REPOSITORY;

import com.example.ankaservice.ENTITY.Prestation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrestationRepository extends JpaRepository<Prestation, Long> {
}
