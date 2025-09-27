package com.example.GestionTaches.service;

import com.example.GestionTaches.entity.Tache;
import com.example.GestionTaches.exception.RessourceIntrouvableException;
import com.example.GestionTaches.repository.TacheRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TacheService {

    private final TacheRepository tacheRepository;

    public TacheService(TacheRepository tacheRepository) {
        this.tacheRepository = tacheRepository;
    }

    public Tache ajouterTache(Tache tache) {
        return tacheRepository.save(tache);
    }

    public List<Tache> getToutesLesTaches() {
        return tacheRepository.findAll();
    }

    public Tache getTacheParId(Long id) {
        return tacheRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Tache non trouvée avec id : " + id));
    }

    public void supprimerTache(Long id) {
        if(!tacheRepository.existsById(id)) {
            throw new RessourceIntrouvableException("Tache non trouvée avec id : " + id);
        }
        tacheRepository.deleteById(id);
    }
}
