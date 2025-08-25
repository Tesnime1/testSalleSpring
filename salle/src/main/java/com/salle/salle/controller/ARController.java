package com.salle.salle.controller;
import java.security.Principal;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import com.salle.salle.model.Gerant_salle;
import com.salle.salle.model.Lieu_salle;
import com.salle.salle.model.Salle;
import com.salle.salle.model.User_Salle;
import com.salle.salle.service.Gerant_salleService;
import com.salle.salle.service.Lieu_salleService;
import com.salle.salle.service.SalleService;
import com.salle.salle.service.UserSalleService;

import org.springframework.web.bind.annotation.*;

@RestController
public class ARController {

    private  UserSalleService userSalleService;

    @Autowired
    private Lieu_salleService lieuSalleService;
      
    @Autowired
    private  SalleService salleService;

    @Autowired
    private Gerant_salleService gerantService;
    public ARController(UserSalleService userSalleService ) {
        
        this.userSalleService = userSalleService;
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
   String username = principal.getName();

    // 🔹 Charge le user depuis la base
    User_Salle user = userSalleService.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));

    // 🔹 Associe le user à la salle
    salle.setUser(user);
    
    // ======= Gestion du Lieu =======
    Lieu_salle lieu = salle.getLieu();
    if (lieu != null) {
        Optional<Lieu_salle> existingLieu =
                lieuSalleService.findByNameAndAdresse(lieu.getName(), lieu.getAdresse());

        if (existingLieu.isPresent()) {
            salle.setLieu(existingLieu.get()); // réutiliser le lieu existant
        } else {
            lieu = lieuSalleService.createlieu(lieu); // créer un nouveau lieu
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
        return lieuSalleService.getAllL();
    }

    @PostMapping("/popupAjoutgerant")
    public Gerant_salle creategerantSalle(@RequestBody Gerant_salle gerant) {       
    return gerantService.createGerant(gerant);
    }

    @GetMapping("/Gerants")
    public List<Gerant_salle> getGerant() {
        return gerantService.getAllGerant();
    }
    
}
//     @GetMapping
//     public List<Map<String, String>> getAllLieux() {
//     List<Lieu_salle> lieux = lieuSalleService.getAllL();
//     List<Map<String, String>> result = new ArrayList<>();

//     for (Lieu_salle l : lieux) {
//         Map<String, String> map = new HashMap<>();
//         map.put("id", l.getId().toString()); // utile pour lier la salle
//         map.put("nom", l.getName());
//         map.put("adresse", l.getAdresse());
//         result.add(map);
//     }

//     return result;
// }

    //AJOUT d'une salle par l'admin 
    // @PostMapping("/AjoutduneSalle")
    // public Salle AjoutSalle( @RequestBody Salle salle) {
    //     return salleService.createSalle(salle) ;
    // }}









    

