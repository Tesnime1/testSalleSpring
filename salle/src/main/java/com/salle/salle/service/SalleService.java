package com.salle.salle.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.salle.salle.model.Salle;
import com.salle.salle.model.Salle.SalleType;
import com.salle.salle.repository.SalleRepository;

@Service
public class SalleService {
private final SalleRepository salleRepository;

public SalleService(SalleRepository salleRepository ){
this.salleRepository=salleRepository;
}

public Salle createSalle(Salle salle) {
return salleRepository.save(salle);
}

public void deleteSalle(Long id) {
salleRepository.deleteById(id);
}

public List<Salle> getAllS() {
return salleRepository.findAll();
}
//   public List<Salle> getAllTypes(SalleType type) {
//         return salleRepository.findByType(type);
//     }

 //Récupérer tous les types depuis l'enum
    public List<SalleType> getAllTypes() {
        return Arrays.asList(SalleType.values());
    }
}