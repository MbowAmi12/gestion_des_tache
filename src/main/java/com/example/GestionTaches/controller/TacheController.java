package com.example.GestionTaches.controller;

import com.example.GestionTaches.entity.Tache;
import com.example.GestionTaches.service.TacheService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/taches")
public class TacheController {

    private final TacheService tacheService;

    public TacheController(TacheService tacheService) {
        this.tacheService = tacheService;
    }

    @GetMapping
    public List<Tache> getToutesLesTaches() {
        return tacheService.getToutesLesTaches();
    }

    @PostMapping
    public ResponseEntity<Tache> ajouterTache(@RequestBody Tache tache) {
        Tache saved = tacheService.ajouterTache(tache);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerTache(@PathVariable Long id) {
        tacheService.supprimerTache(id);
        return ResponseEntity.noContent().build();
    }
}
