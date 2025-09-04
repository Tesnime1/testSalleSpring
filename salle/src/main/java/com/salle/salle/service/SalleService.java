package com.salle.salle.service;

import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;
import com.salle.salle.model.Reservation;
import com.salle.salle.model.Salle;
import com.salle.salle.model.Salle.SalleType;
import com.salle.salle.repository.ReservationRepository;
import com.salle.salle.repository.SalleRepository;

@Service
public class SalleService {

private final SalleRepository salleRepository;
private ReservationRepository reservationRepo;
public SalleService(SalleRepository salleRepository,ReservationRepository reservationRepo ){
this.salleRepository=salleRepository;
this.reservationRepo=reservationRepo;
}

public Salle createSalle(Salle salle) {
return salleRepository.save(salle);
}

public void deleteSalle(Long id) {
salleRepository.deleteById(id);
}

public List<Salle> getAllS() {
return salleRepository.findAll();


}
  public List<Salle> getSallesByLieu(Long lieuId) {
        return salleRepository.findByLieuId(lieuId);
    }

    public List<Reservation> getReservationsBySalle(Long salleId) {
        return reservationRepo.findBySalleId(salleId);
    }
//  public List<Salle> getSallesDisponibles(Long lieuId) {
        
//         return salleRepository.findByLieu_IdAndAvailabeTrue(lieuId);
//     }

 //Récupérer tous les types depuis l'enum
    public List<SalleType> getAllTypes() {
        return Arrays.asList(SalleType.values());
    }


      
}

