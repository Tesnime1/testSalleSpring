package com.salle.salle.service;

import java.util.List;

import org.springframework.stereotype.Service;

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

}