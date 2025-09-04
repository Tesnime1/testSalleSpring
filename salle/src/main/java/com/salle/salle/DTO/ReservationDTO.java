package com.salle.salle.DTO;

import java.time.LocalDate;

public class ReservationDTO {
    private String lieu;
    private String adresse;
    private String salle;
    private String username;
    private LocalDate dateReservation;
 private String nom;
 private String telephone;
    public ReservationDTO(String lieu, String adresse, String salle, String username, LocalDate dateReservation,String nom,String telephone) {
        this.lieu = lieu;
        this.adresse = adresse;
        this.salle = salle;
        this.username = username;
        this.dateReservation=dateReservation; 
        this.nom=nom;
        this.telephone=telephone;

    }

    // Getters & Setters
    public String getLieu() { return lieu; }
    public void setlieu(String lieu) { this.lieu = lieu; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public String getSalle() { return salle; }
    public void setSalle(String salle) { this.salle = salle; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }


    public LocalDate getDateReservation() { return dateReservation; }
    public void setDateReservation(LocalDate dateReservation) { this.dateReservation = dateReservation; }

}
