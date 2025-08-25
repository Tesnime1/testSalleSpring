package com.salle.salle.model;

import jakarta.persistence.*;

@Entity
@Table(name="Salle")
public class Salle {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long Id;

    @Column(name="nom",nullable = false)
    private String nom;

    @Enumerated(EnumType.STRING)
    public SalleType type;
    public enum SalleType{
        conference,
        evenmentiel,
        formation,
     }
     
    @ManyToOne
    @JoinColumn(name = "User_id")
    private User_Salle user;
    
     public User_Salle getUser() {
        return user;
    }

    public void setUser(User_Salle user) {
        this.user= user;
    }

    @ManyToOne  // permet de créer un lieu automatiquement
    @JoinColumn(name = "lieu_id")
    private Lieu_salle lieu;

    @ManyToOne // permet de créer un lieu automatiquement
    @JoinColumn(name = "gerant_id")
    private Gerant_salle gerant ;

    private boolean availabe = true;
    @Column(name="capacity",nullable = false)
    private int capacity;
    //getters and setters
        public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }

    public Lieu_salle getLieu() {
    return lieu;
    }
    public void setLieu(Lieu_salle lieu) {
    this.lieu = lieu;
    }
       public Gerant_salle getGerant() {
    return gerant;
    }
    public void setGerant(Gerant_salle gerant) {
    this.gerant = gerant;
    }
    public int getCapacity() {
        return capacity;
    }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    } 
      public boolean isAvailable() {
        return availabe;
    }
    public void setAvailable(boolean availabe) {
        this.availabe = availabe;
    }
  
     public SalleType getType() {
        return type;
    }

    public void setType(SalleType type) {
        this.type = type;
    }
 
    // --- Getters & Setters ---
    public Long getId() {
        return Id;
    }
    public void setId(Long Id) {
        this.Id = Id;
    }
}
