package com.example.ankaservice.ENTITY;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Ville")
@Data
public class Ville {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idVille")
        private Long id;

        @Column(name = "nomVile", nullable = false)
        private String name;

        @ManyToOne
        @JoinColumn(name = "idPays")
        private Pays pays;

        @OneToMany(mappedBy = "ville")
        private List<Utilisateur> users;

        @OneToMany(mappedBy = "ville")
        private List<ZoneDeService> serviceZones = new ArrayList<>();

        // les getters et setters

        public Long getId() {
                return id;
        }

        public void setId(Long id) {
                this.id = id;
        }

        public String getName() {
                return name;
        }

        public void setName(String name) {
                this.name = name;
        }

        public Pays getPays() {
                return pays;
        }

        public void setPays(Pays pays) {
                this.pays = pays;
        }

        public List<Utilisateur> getUsers() {
                return users;
        }

        public void setUsers(List<Utilisateur> users) {
                this.users = users;
        }

        public List<ZoneDeService> getServiceZones() {
                return serviceZones;
        }

        public void setServiceZones(List<ZoneDeService> serviceZones) {
                this.serviceZones = serviceZones;
        }
}
