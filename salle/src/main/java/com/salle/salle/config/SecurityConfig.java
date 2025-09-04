package com.salle.salle.config;

import com.salle.salle.model.User_Salle;
import com.salle.salle.repository.UserSalleRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Autowired
    private UserSalleRepository userSalleRepository;

    // 1. Encoder de mots de passe
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    // 2. Chargement de l'utilisateur depuis la base
 @Bean
public UserDetailsService userDetailsService() {
    return username -> {
        User_Salle user = userSalleRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé"));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole().name())
                .build();
    };
}

    // 3. Configuration sécurité
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/","/loginpage", "/style.css", "/js/**","/signIn","/register","/signin","/popupAjoutGerant","/salles/*/reservations","/reservations","/lieux/*/salles","/index.css","/salleReunion.png","/rapport","/reports/**","/rapport2.jasper").permitAll()
                .requestMatchers("/principal").hasRole("ADMIN")
                .requestMatchers("/AjoutduneSalle").hasRole("ADMIN")
                .requestMatchers("/acceuil/**").hasRole("CLIENT")
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/loginpage") // GET /login pour la vue
                .loginProcessingUrl("/login") // POST /login pour traitement
                .failureUrl("/login?error=true") 
                .successHandler((request, response, authentication) -> {       // callback après un succès d’authentification.
                String username = authentication.getName(); // username de user connecté  authentication.getAuthorities():retourne la liste des privilige d'utilisateur
                //  .iterator().next()
                // Comme getAuthorities() retourne une collection, il faut un moyen d’accéder à un élément.Ici, on prend le premier rôle de la liste.
                //  Attention : si ton utilisateur a plusieurs rôles, tu risques de n’en lire qu’un seul.getAuthority() qui retourne le nom du rôle en String
                String role = authentication.getAuthorities().iterator().next().getAuthority();
                System.out.println("✅ Login réussi : " + username + " avec rôle " + role);
                       // c'etait juste pour recuperer id  "+ user.getId()" Dans send redirect
                      // User_Salle user = userSalleRepository.findByUsername(username)
                     // .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
                  if ("ROLE_ADMIN".equals(role)) {
                        response.sendRedirect("/principal");
                    } else {
                        response.sendRedirect("/acceuil" );
                    }
                })

                .permitAll()
            )
            .logout(logout -> logout.permitAll());
           // Ça veut dire que tout le monde (même sans être connecté) a le droit d’appeler /logout.Sinon, Spring aurait exigé d’être authentifié avant de pouvoir se déconnecter (ce qui serait un peu contradictoire
           //"Voici la configuration de sécurité que j’ai définie, applique-la sur toutes mes requêtes HTTP."
         return http.build(); 
    }
}
