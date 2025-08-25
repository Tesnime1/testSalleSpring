package com.salle.salle.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.salle.salle.model.Lieu_salle;
import com.salle.salle.model.Salle.SalleType;
import com.salle.salle.model.User_Salle;
import com.salle.salle.service.Lieu_salleService;
import com.salle.salle.service.SalleService;
import com.salle.salle.service.UserSalleService;


@Controller
public class PageController {
  @Autowired
    private UserSalleService userSalleService;
    @Autowired
    private Lieu_salleService lieu_salleService;
      @Autowired
    private SalleService salleService;
    
  
  
    @GetMapping("/loginpage")
    public String loginPage() {
    return "Login"; // login.html dans /templates/
    }
    
//   @GetMapping("/home")
//     public String afficherHome(Model model) {
//     List<Lieu_salle> lieux = lieu_salleService.getAllL();  // récupère tous les lieux
//     model.addAttribute("lieux", lieux);                  // envoie à la vue
//     return "acceuilAdmin";                               // ton template HTML
// }

    @GetMapping("/home")
    public String homepage() {
        return "acceuilAdmin";
    }
    

    @GetMapping("/signin")
    public String afficherSignin() {
    return "signin"; // ça va chercher signin.html dans /templates
     }

 
     @GetMapping("/acceuil/{id}")
    public String afficherAcceuilClient(@PathVariable Long id, Model model) {
        User_Salle user = userSalleService.getUserById(id).orElse(null);
        if (user == null) {
            return "error"; // templates/error.html
        }

        List<SalleType> types = salleService.getAllTypes();
        List<Lieu_salle> lieux = lieu_salleService.getAllL();
        model.addAttribute("type", types);
        model.addAttribute("lieux", lieux);
        model.addAttribute("user", user);
        return "acceuilClient"; // templates/acceuilClient.html
     }
}







    

