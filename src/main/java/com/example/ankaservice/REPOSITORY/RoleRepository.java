package com.example.ankaservice.REPOSITORY;

import com.example.ankaservice.ENTITY.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByNomRole(String nomRole);
}
