package com.salle.salle.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.salle.salle.model.Gerant_salle;
import com.salle.salle.repository.Gerant_salleRepository;

@Service
public class Gerant_salleService {

    private Gerant_salleRepository gerantRepository;
    private Gerant_salleService(Gerant_salleRepository gerantRepository){
        this.gerantRepository=gerantRepository;
    }

public Gerant_salle createGerant(Gerant_salle gerant ) {
  return gerantRepository.save(gerant);
}
 public List<Gerant_salle> getAllGerant() {
        return gerantRepository.findAll();
    }
      public Optional<Gerant_salle> findById(Long id) {
        return gerantRepository.findById(id);
    }

}
