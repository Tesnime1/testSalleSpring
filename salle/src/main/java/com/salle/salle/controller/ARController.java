package com.salle.salle.controller;
import java.security.Principal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.salle.salle.model.Gerant_salle;
import com.salle.salle.model.Lieu_salle;
import com.salle.salle.model.Reservation;
import com.salle.salle.model.Salle;
import com.salle.salle.model.User_Salle;
import com.salle.salle.repository.ReservationRepository;
import com.salle.salle.repository.SalleRepository;
import com.salle.salle.repository.UserSalleRepository;
import com.salle.salle.service.Gerant_salleService;
import com.salle.salle.service.Lieu_salleService;
import com.salle.salle.service.ReservationService;
import com.salle.salle.service.SalleService;
import com.salle.salle.service.UserSalleService;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.*;


@RestController
public class ARController {

    private  UserSalleService userSalleService;

    @Autowired
    private Lieu_salleService lieu_salleService;
      
    @Autowired
    private  SalleService salleService;

    @Autowired
    private UserSalleRepository userSalleRepository;
    @Autowired
    private SalleRepository salleRepository;
    @Autowired
    private ReservationService reservationService;
    @Autowired
    private Gerant_salleService gerantService;
    @Autowired
    private ReservationRepository reservationRepository;
    public ARController(UserSalleService userSalleService,Lieu_salleService lieu_salleService ) {
        
        this.userSalleService = userSalleService;
        this.lieu_salleService=lieu_salleService;
    }



    @PostMapping("/register")
    public ResponseEntity<?> signIn(@RequestBody User_Salle user) {
    if (userSalleService.findByUsername(user.getUsername()).isPresent()) {
        return ResponseEntity.badRequest().body("Utilisateur existe déjà !");
    }

    userSalleService.registerUser(user);
    return ResponseEntity.ok("Utilisateur ajouté avec succès !");
    }

    @GetMapping("/salles")
    public List<Salle> getAllSalles() {
        return salleService.getAllS();
    }
 
   @PostMapping("/AjoutduneSalle")
   public Salle createSalle(@RequestBody Salle salle,Principal principal) {
 
    
    // ======= Gestion du Lieu =======
    Lieu_salle lieu = salle.getLieu();
    if (lieu != null) {
        Optional<Lieu_salle> existingLieu =
                lieu_salleService.findByNameAndAdresse(lieu.getName(), lieu.getAdresse());

        if (existingLieu.isPresent()) {
            salle.setLieu(existingLieu.get()); // réutiliser le lieu existant
        } else {
            lieu = lieu_salleService.createlieu(lieu); // créer un nouveau lieu
            salle.setLieu(lieu);
        }
    }

    // ======= Gestion du Gérant =======
    Gerant_salle gerant = salle.getGerant();
    if (gerant != null) {
        Optional<Gerant_salle> existingGerant =
                gerantService.findById(gerant.getId());

        if (existingGerant.isPresent()) {
            salle.setGerant(existingGerant.get()); // réutiliser le gérant existant
        } else {
            gerant = gerantService.createGerant(gerant); // créer un nouveau gérant
            salle.setGerant(gerant);
        }
    }

    // ======= Création de la Salle =======
    return salleService.createSalle(salle);
}

    @GetMapping("/lieux")
    public List<Lieu_salle> getAllLieux() {
        return lieu_salleService.getAllL();
    }

    @PostMapping("/popupAjoutgerant")
    public Gerant_salle creategerantSalle(@RequestBody Gerant_salle gerant) {       
    return gerantService.createGerant(gerant);
    }

    @GetMapping("/Gerants")
    public List<Gerant_salle> getGerant() {
        return gerantService.getAllGerant();
    }


// 1️⃣ Récupérer les salles d’un lieu + type + capacité
    @GetMapping("/lieux/{lieuId}/salles")
    public List<Salle> getSallesByLieu(@PathVariable Long lieuId) {
        return salleService.getSallesByLieu(lieuId);
    }
   // 2️⃣ Récupérer les réservations (dates occupées) d’une salle
    @GetMapping("/salles/{salleId}/reservations")
    public List<Reservation> getReservationsBySalle(@PathVariable Long salleId) {
        return salleService.getReservationsBySalle(salleId);
    }
@PostMapping("/reservations")
public ResponseEntity<?> createReservation(@RequestBody Reservation reservation, Principal principal) {
    try {
        // 1. Récupérer l'utilisateur connecté
        String username = principal.getName();
        User_Salle user = userSalleRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // 2. Vérifier que la salle existe
        Salle salle = salleRepository.findById(reservation.getSalle().getId())
                .orElseThrow(() -> new RuntimeException("Salle non trouvée"));

        // 3. Vérifier qu’il n’y a pas déjà une réservation pour cette salle à cette date
        boolean dejaReserve = reservationRepository
                .existsBySalleIdAndDateReservation(salle.getId(), reservation.getDateReservation());

        if (dejaReserve) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT) // 409
                    .body("⚠️ Cette salle est déjà réservée pour cette date !");
        }

        // 4. Associer et sauvegarder
        reservation.setSalle(salle);
        reservation.setUser(user);
        Reservation saved = reservationService.createReservation(reservation);

        return ResponseEntity.ok(saved);

    } catch (Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Erreur lors de la réservation : " + e.getMessage());
    }
}


 
//     @GetMapping("/{lieuId}/salles")
//     public List<Salle> getSallesDisponibles(@PathVariable Long lieuId) {
//         return salleService.getSallesDisponibles(lieuId);
//     }

//    @PostMapping("/salles/{salleId}/reserver")
// public ResponseEntity<Salle> reserverSalle(
//         @PathVariable Long salleId,
//         Principal principal,HttpServletRequest request) {
//    System.out.println("=== DEBUG RESERVATION ===");
//     System.out.println("SalleId: " + salleId);
//     System.out.println("Principal: " + (principal != null ? principal.getName() : "null"));
//     System.out.println("Request headers: " + Collections.list(request.getHeaderNames()));
    
//     // 🔹 Récupérer l'utilisateur connecté
//     String username = principal.getName();
//     User_Salle user = userSalleService.findByUsername(username)
//             .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

//     // 🔹 Réserver la salle via le service
//     Salle salle = lieu_salleService.reserverSalle(salleId, user);

//     return ResponseEntity.ok(salle);
 
//     // ... reste du code

// }



}









    

