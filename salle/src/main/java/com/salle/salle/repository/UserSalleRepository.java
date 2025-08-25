package com.salle.salle.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.salle.salle.model.User_Salle;

public interface UserSalleRepository extends JpaRepository<User_Salle,Long> {
      User_Salle findByUsernameAndPassword(String username, String password);
       Optional<User_Salle> findByUsername(String username);
         boolean existsByUsername(String username);
}
