package com.example.ankaservice.REPOSITORY;

import com.example.ankaservice.ENTITY.ServicePropose;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepository extends JpaRepository<ServicePropose, Long> {
}
