package com.salle.salle.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import jakarta.persistence.*;


@Entity
@Table(
    name = "reservation",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"salle_id", "date_reservation"})
    }
)
public class Reservation {
    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    private Long id_reservation;

      
     @ManyToOne
     @JoinColumn(name="salle_id")
     private Salle salle;

     public Salle getSalle() {
        return salle;
    }

     public void setSalle(Salle salle) {
         this.salle = salle;
     }
     @ManyToOne
     @JoinColumn(name = "User_id")
     private User_Salle user_Salle;
    
     public User_Salle getUser() {
        return user_Salle;
     }

    public void setUser(User_Salle user_Salle) {
        this.user_Salle= user_Salle;
    }

    public Long getId_reservation() {
        return id_reservation;
    }
    public void setId_reservation(Long id_reservation) {
        this.id_reservation = id_reservation;
    }
        @Column(name = "date_reservation", nullable = false)
    private LocalDate dateReservation;
    public LocalDate getDateReservation() {
        return dateReservation;
    }
    public void setDateReservation(LocalDate dateReservation) {
        this.dateReservation = dateReservation;
    }


}
