package com.example.GestionTaches.controller;

import com.example.GestionTaches.entity.Tache;
import com.example.GestionTaches.repository.TacheRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class TacheControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TacheRepository tacheRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        tacheRepository.deleteAll();
    }

    @Test
    void testAjouterEtGetTache() throws Exception {
        Tache tache = new Tache("Test POST", "Description test");

        // POST
        mockMvc.perform(post("/api/taches")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(tache)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.titre").value("Test POST"))
                .andExpect(jsonPath("$.description").value("Description test"));

        // GET
        mockMvc.perform(get("/api/taches"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].titre").value("Test POST"));
    }

    @Test
    void testSupprimerTache() throws Exception {
        Tache tache = tacheRepository.save(new Tache("Tâche à supprimer", "Desc"));

        // DELETE
        mockMvc.perform(delete("/api/taches/{id}", tache.getId()))
                .andExpect(status().isNoContent());

        // Vérifier que la liste est vide
        mockMvc.perform(get("/api/taches"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isEmpty());
    }
}
