package com.salle.salle.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.salle.salle.model.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation,Long>{
     List<Reservation> findBySalleId(Long salleId);
         boolean existsBySalleIdAndDateReservation(Long salleId, LocalDate dateReservation);
    List<Reservation> findByDateReservationBetween(LocalDate startDate, LocalDate endDate);

}
