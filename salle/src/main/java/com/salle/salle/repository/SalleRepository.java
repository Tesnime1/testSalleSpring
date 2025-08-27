package com.salle.salle.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.salle.salle.model.Salle;

public interface SalleRepository extends JpaRepository<Salle,Long>{
      List<Salle> findByAvailabeTrue(); 
      
            List<Salle> findByLieuId(Long lieuId);

}
