package com.salle.salle.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class PageController {
    
    @GetMapping("/loginpage")
    public String loginPage() {
    return "Login"; // login.html dans /templates/
    }
    @GetMapping("/")
    public String indexPage(  ) {
    return "index";
    }


    @GetMapping("/home")
    public String homepage() {
        return "acceuilAdmin";
    }
    @GetMapping("/principal")
    public String principalPage() {
        return "affichereservation";
    }

    @GetMapping("/signin")
    public String afficherSignin() {
    return "signin"; // ça va chercher signin.html dans /templates
     }

      @GetMapping("/acceuil")
    public String afficherAcceuilClient() {     
        return "acceuilClient"; // templates/acceuilClient.html
     }

//  noralement sans envoyer le id ca marche 
    //  @GetMapping("/acceuil/{id}")
    // public String afficherAcceuilClient(@PathVariable Long id, Model model) {
    //     User_Salle user = userSalleService.getUserById(id).orElse(null);
    //     if (user == null) {
    //         return "error"; // templates/error.html
    //     }

    //     List<SalleType> types = salleService.getAllTypes();
    //     List<Lieu_salle> lieux = lieu_salleService.getAllL();
    //     model.addAttribute("type", types);
    //     model.addAttribute("lieux", lieux);
    //     model.addAttribute("user", user);
    //     return "acceuilClient"; // templates/acceuilClient.html
    //  }
//   @GetMapping("/home")
//     public String afficherHome(Model model) {
//     List<Lieu_salle> lieux = lieu_salleService.getAllL();  // récupère tous les lieux
//     model.addAttribute("lieux", lieux);                  // envoie à la vue
//     return "acceuilAdmin";                               // ton template HTML
// }



}







    

