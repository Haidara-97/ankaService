package com.example.ankaservice.ENTITY;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "Pays")
@Data
public class Pays {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idPays")
        private Long idPays;

        @Column(name = "nomPays", nullable = false)
        private String name;

        @OneToMany(mappedBy = "pays")
        private List<Ville> villes;
    }

