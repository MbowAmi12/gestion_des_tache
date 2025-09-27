package com.example.GestionTaches;

import com.example.GestionTaches.entity.Tache;
import com.example.GestionTaches.repository.TacheRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GestionTachesApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestionTachesApplication.class, args);
	}

	// Ajouter automatiquement des tâches au démarrage
	@Bean
	CommandLineRunner runner(TacheRepository tacheRepository) {
		return args -> {
			tacheRepository.save(new Tache("Apprendre Spring Boot", "Faire le TP complet"));
			tacheRepository.save(new Tache("Tester l'API", "Vérifier GET, POST et DELETE"));
		};
	}
}
