package com.example.ankaservice.ENTITY;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "CategorieService")
@Data

public class CategorieService {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idCat")
        private Long idCtService;

        @Column(name = "nom", nullable = false)
        private String nomCategorie;

        @Column(name = "description", columnDefinition = "TEXT")
        private String description;

        @OneToMany(mappedBy = "categorie")
        private List<ServicePropose> services;
}
