package com.example.ankaservice.ENTITY;


import jakarta.persistence.Entity;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "configuration_quota")
public class ConfigurationQuota {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idConfigurationQuota")
    private Long idConfigurationQuota;

    @Column(nullable = false)
    private Integer quotaMensuel;

    @Column(nullable = false)
    private LocalDate dateDebutApplication;

    private LocalDate dateFinApplication;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime dateCreation;

    @UpdateTimestamp
    private LocalDateTime dateModification;
}
