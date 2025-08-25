package com.salle.salle.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.salle.salle.model.Lieu_salle;
import com.salle.salle.repository.Lieu_salleRepository;

@Service
public class Lieu_salleService {
private final Lieu_salleRepository lieu_salleRepository; 

private Lieu_salleService(Lieu_salleRepository lieu_salleRepository){
this.lieu_salleRepository=lieu_salleRepository;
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
}
