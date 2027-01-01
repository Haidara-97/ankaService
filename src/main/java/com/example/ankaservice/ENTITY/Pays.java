package com.example.ankaservice.ENTITY;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Pays")

public class Pays {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idPays")
        private Long idPays;

        @Column(name = "nomPays", nullable = false)
        private String name;

        @OneToMany(mappedBy = "pays")
        private List<Ville> villes;

        public Long getIdPays() {
                return idPays;
        }

        public void setIdPays(Long idPays) {
                this.idPays = idPays;
        }

        public String getName() {
                return name;
        }

        public void setName(String name) {
                this.name = name;
        }

        public List<Ville> getVilles() {
                return villes;
        }

        public void setVilles(List<Ville> villes) {
                this.villes = villes;
        }
}

