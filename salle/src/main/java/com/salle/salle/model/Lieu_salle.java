package com.salle.salle.model;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name="Lieu_salle")
public class Lieu_salle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    public Long getId() {
        return Id;
    }
    public void setId(Long id) {
        Id = id;
    }
    @Column(name = "name",nullable = false)
    private String name;
    @Column(name="adresse",nullable = false)
    private String  adresse;
    
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getAdresse() {
        return adresse;
    }
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }
   @OneToMany(mappedBy = "lieu")
    private List<Salle> salles;

}
