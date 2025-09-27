package com.example.GestionTaches.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "taches")
public class Tache {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String description;
    private boolean terminee = false;
    private LocalDateTime dateCreation = LocalDateTime.now();

    public Tache() {}

    public Tache(String titre, String description) {
        this.titre = titre;
        this.description = description;
    }

    public Long getId() { return id; }
    public String getTitre() { return titre; }
    public String getDescription() { return description; }
    public boolean isTerminee() { return terminee; }
    public LocalDateTime getDateCreation() { return dateCreation; }

    public void setId(Long id) { this.id = id; }
    public void setTitre(String titre) { this.titre = titre; }
    public void setDescription(String description) { this.description = description; }
    public void setTerminee(boolean terminee) { this.terminee = terminee; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }
}
