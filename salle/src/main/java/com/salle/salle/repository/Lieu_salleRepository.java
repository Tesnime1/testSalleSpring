package com.salle.salle.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.salle.salle.model.Lieu_salle;

public interface Lieu_salleRepository extends JpaRepository<Lieu_salle,Long>{
      List<Lieu_salle> findAll();
      Optional<Lieu_salle> findByNameAndAdresse( String name,String adresse);
 Optional<Lieu_salle> findById(Long id);
}
