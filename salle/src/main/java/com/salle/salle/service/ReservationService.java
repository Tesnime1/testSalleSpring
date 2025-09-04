package com.salle.salle.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.salle.salle.DTO.ReservationDTO;
import com.salle.salle.model.Reservation;
import com.salle.salle.repository.ReservationRepository;

@Service
public class ReservationService{
    private final ReservationRepository reservationRepo;
    public ReservationService(ReservationRepository reservationRepo){
      this.reservationRepo=reservationRepo;

    }
    public Reservation createReservation(Reservation reservation){
      return reservationRepo.save(reservation);
    }
    public List<Reservation> getAllReservations(){
      return reservationRepo.findAll();
    }
        public List<ReservationDTO> getReservationsBetweenDates() {
        List<Reservation> reservations = reservationRepo.findAll();

        return reservations.stream()
                .map(r -> new ReservationDTO(     
                    
                        r.getSalle().getLieu().getName(),     // nomlieu
                        r.getSalle().getLieu().getAdresse(), // Adresse
                        r.getSalle().getNom(),               // Salle
                        r.getUser().getUsername(),            // Utilisateur
                        r.getDateReservation(),
                        r.getSalle().getGerant() != null ? r.getSalle().getGerant().getNom() : "Not Available",
                        r.getSalle().getGerant() != null ? r.getSalle().getGerant().getTelephone() : "Not Available"
      
                ))
                .toList();
    }
    
    //         public List<ReservationDTO> getReservationsBetweenDates() {
    //     LocalDate startDate = LocalDate.of(2025, 8, 27);
    //     LocalDate endDate = LocalDate.of(2025, 8, 31);
    //     List<Reservation> reservations = reservationRepo.findByDateReservationBetween(startDate, endDate);

    //     return reservations.stream()
    //             .map(r -> new ReservationDTO(     
                    
    //                     r.getSalle().getLieu().getName(),     // nomlieu
    //                     r.getSalle().getLieu().getAdresse(), // Adresse
    //                     r.getSalle().getNom(),               // Salle
    //                     r.getUser().getUsername(),            // Utilisateur
    //                     r.getDateReservation(),
    //                     r.getSalle().getGerant() != null ? r.getSalle().getGerant().getNom() : "Not Available",
    //                     r.getSalle().getGerant() != null ? r.getSalle().getGerant().getTelephone() : "Not Available"
      
    //             ))
    //             .toList();
    // }

}