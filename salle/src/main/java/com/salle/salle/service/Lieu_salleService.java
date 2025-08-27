package com.salle.salle.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.salle.salle.model.Lieu_salle;
import com.salle.salle.model.Salle;
import com.salle.salle.model.User_Salle;
import com.salle.salle.repository.Lieu_salleRepository;
import com.salle.salle.repository.SalleRepository;
import com.salle.salle.repository.UserSalleRepository;

@Service
public class Lieu_salleService {
private final Lieu_salleRepository lieu_salleRepository; 
   private final SalleRepository salleRepository;
    private final UserSalleRepository userRepository;

 public Lieu_salleService(Lieu_salleRepository lieu_salleRepository,
                       SalleRepository salleRepository,
                       UserSalleRepository userRepository) {
        this.lieu_salleRepository = lieu_salleRepository;
        this.salleRepository = salleRepository;
        this.userRepository = userRepository;
    }

public Lieu_salle createlieu(Lieu_salle lieu) {
  return lieu_salleRepository.save(lieu);
}
 public List<Lieu_salle> getAllL() {
        return lieu_salleRepository.findAll();
    }
    
        public Optional<Lieu_salle> findByNameAndAdresse(String name, String adresse) {
        return lieu_salleRepository.findByNameAndAdresse(name, adresse);
    }
 

    // Récupérer salles disponibles selon lieu
   

    // Réserver une salle
//  public Salle reserverSalle(Long salleId, User_Salle user_Salle) {
//     Salle salle = salleRepository.findById(salleId)
//             .orElseThrow(() -> new RuntimeException("Salle introuvable"));

//     if (!salle.isAvailable()) {
//         throw new RuntimeException("Salle déjà réservée !");
//     }

//     salle.setAvailable(false);
//     // salle.setUser(user_Salle);
//     // salle.setDateReservation(LocalDateTime.now());

//     return salleRepository.save(salle);
    
// }



}
