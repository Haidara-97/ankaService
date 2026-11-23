package com.example.ankaservice.ENTITY;

import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "Role")
@Data

public class Role {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idRole")
        private Long idRole;

        @Column(name = "nomRole", nullable = false, unique = true)
        private String nomRole;

        // Relation avec les utilisateurs
        @ManyToMany(mappedBy = "roles")
        private Set<Utilisateur> utilisateurs = new HashSet<>();

        // Les getters et setters


        public Long getIdRole() {
                return idRole;
        }

        public void setIdRole(Long idRole) {
                this.idRole = idRole;
        }

        public String getNomRole() {
                return nomRole;
        }

        public void setNomRole(String nomRole) {
                this.nomRole = nomRole;
        }

        public Set<Utilisateur> getUtilisateurs() {
                return utilisateurs;
        }

        public void setUtilisateurs(Set<Utilisateur> utilisateurs) {
                this.utilisateurs = utilisateurs;
        }
}
