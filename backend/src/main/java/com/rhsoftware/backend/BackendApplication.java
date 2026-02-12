package com.rhsoftware.backend;

import com.rhsoftware.backend.model.*;
import com.rhsoftware.backend.repository.CollaborateurRepository;
import com.rhsoftware.backend.repository.RhUserRepository;
import java.time.LocalDate;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class BackendApplication {
  public static void main(String[] args){ SpringApplication.run(BackendApplication.class,args); }

  @Bean
  CommandLineRunner seedData(CollaborateurRepository collabRepo, RhUserRepository userRepo, PasswordEncoder encoder){
    return args -> {
      if(!userRepo.existsByUsername("rhadmin")){
        RhUser u=new RhUser(); u.setUsername("rhadmin"); u.setPasswordHash(encoder.encode("rhadmin123")); u.setRole(RoleName.ROLE_RH); userRepo.save(u);
      }
      if(collabRepo.count()>0) return;

      Collaborateur c1=new Collaborateur();
      c1.setNom("Diallo"); c1.setPrenom("Fatou"); c1.setEmail("fatou.diallo@maison-services.fr"); c1.setTelephone("0601020304");
      c1.setService(TypeService.NETTOYAGE); c1.setTypeContrat(TypeContrat.CDI); c1.setDateEmbauche(LocalDate.of(2024,9,10)); c1.setActif(true);
      collabRepo.save(c1);

      Collaborateur c2=new Collaborateur();
      c2.setNom("Martin"); c2.setPrenom("Leo"); c2.setEmail("leo.martin@maison-services.fr"); c2.setTelephone("0605060708");
      c2.setService(TypeService.JARDINAGE); c2.setTypeContrat(TypeContrat.CDD); c2.setDateEmbauche(LocalDate.of(2025,2,3)); c2.setActif(true);
      collabRepo.save(c2);
    };
  }
}