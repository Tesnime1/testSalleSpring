package com.salle.salle.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.*;

@Entity
public class Gerant_salle {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id ;

   public Long getId() {
    return id;
}
   public void setId(Long id) {
    this.id = id;
   }
   private String nom;

   public String getNom() {
    return nom;
}
   public void setNom(String nom) {
    this.nom = nom;
   }
   @Column(nullable = false)
   private String telephone;

   public String getTelephone() {
    return telephone;
   }
   public void setTelephone(String telephone) {
    this.telephone = telephone;
   }

   @OneToMany(mappedBy = "gerant")// permet de créer un lieu automatiquement
    private List<Salle> salles;


}
