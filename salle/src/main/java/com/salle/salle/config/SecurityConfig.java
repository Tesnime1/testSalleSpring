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
                .requestMatchers("/loginpage", "/style.css", "/js/**","/signIn","/register","/signin","/popupAjoutGerant","/salles/*/reservations","/reservations","/lieux/*/salles").permitAll()
                .requestMatchers("/home").hasRole("ADMIN")
                .requestMatchers("/AjoutduneSalle").hasRole("ADMIN")
                .requestMatchers("/acceuil/**").hasRole("CLIENT")
                .anyRequest().authenticated()
            )
        
   
            .formLogin(form -> form
                .loginPage("/loginpage") // GET /login pour la vue
                .loginProcessingUrl("/login") // POST /login pour traitement
                 .failureUrl("/login?error=true") 
                .successHandler((request, response, authentication) -> {
                   String username = authentication.getName();
    String role = authentication.getAuthorities().iterator().next().getAuthority();
    System.out.println("✅ Login réussi : " + username + " avec rôle " + role);
    User_Salle user = userSalleRepository.findByUsername(username)
        .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

                    if ("ROLE_ADMIN".equals(role)) {
                        response.sendRedirect("/home");
                    } else {
                        response.sendRedirect("/acceuil/" + user.getId());
                    }
                })

                .permitAll()
            )
            .logout(logout -> logout.permitAll());

        return http.build();
    }
}
