package com.example.GestionTaches.service;

import com.example.GestionTaches.entity.Tache;
import com.example.GestionTaches.exception.RessourceIntrouvableException;
import com.example.GestionTaches.repository.TacheRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TacheServiceTest {

    private TacheRepository tacheRepository;
    private TacheService tacheService;

    @BeforeEach
    void setUp() {
        tacheRepository = Mockito.mock(TacheRepository.class);
        tacheService = new TacheService(tacheRepository);
    }

    @Test
    void testAjouterTache() {
        Tache tache = new Tache("Test", "Description");
        when(tacheRepository.save(any(Tache.class))).thenReturn(tache);

        Tache result = tacheService.ajouterTache(tache);

        assertEquals("Test", result.getTitre());
        assertEquals("Description", result.getDescription());
        verify(tacheRepository, times(1)).save(tache);
    }

    @Test
    void testGetTacheParIdExistante() {
        Tache tache = new Tache("Test2", "Desc2");
        tache.setId(1L);
        when(tacheRepository.findById(1L)).thenReturn(Optional.of(tache));

        Tache result = tacheService.getTacheParId(1L);

        assertEquals(1L, result.getId());
        assertEquals("Test2", result.getTitre());
        verify(tacheRepository, times(1)).findById(1L);
    }

    @Test
    void testGetTacheParIdNonExistante() {
        when(tacheRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(RessourceIntrouvableException.class, () -> tacheService.getTacheParId(1L));
        verify(tacheRepository, times(1)).findById(1L);
    }

    @Test
    void testSupprimerTacheExistante() {
        when(tacheRepository.existsById(1L)).thenReturn(true);
        tacheService.supprimerTache(1L);
        verify(tacheRepository, times(1)).deleteById(1L);
    }

    @Test
    void testSupprimerTacheNonExistante() {
        when(tacheRepository.existsById(1L)).thenReturn(false);
        assertThrows(RessourceIntrouvableException.class, () -> tacheService.supprimerTache(1L));
        verify(tacheRepository, times(1)).existsById(1L);
    }
}
