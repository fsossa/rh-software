package com.rhsoftware.backend;

import com.rhsoftware.backend.model.Collaborateur;
import com.rhsoftware.backend.model.TypeContrat;
import com.rhsoftware.backend.model.TypeService;
import com.rhsoftware.backend.repository.CollaborateurRepository;
import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BackendApplication {

  public static void main(String[] args) {
    SpringApplication.run(BackendApplication.class, args);
  }

  @Bean
  CommandLineRunner seedData(CollaborateurRepository repository) {
    return args -> {
      if (repository.count() > 0) {
        return;
      }

      repository.save(new Collaborateur(
          null,
          "Diallo",
          "Fatou",
          "fatou.diallo@maison-services.fr",
          "0601020304",
          TypeService.NETTOYAGE,
          TypeContrat.CDI,
          LocalDate.of(2024, 9, 10),
          true));

      repository.save(new Collaborateur(
          null,
          "Martin",
          "Leo",
          "leo.martin@maison-services.fr",
          "0605060708",
          TypeService.JARDINAGE,
          TypeContrat.CDD,
          LocalDate.of(2025, 2, 3),
          true));
    };
  }
}
