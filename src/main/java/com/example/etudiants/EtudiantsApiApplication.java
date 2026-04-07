package com.example.etudiants;

import com.example.etudiants.entity.Departement;
import com.example.etudiants.entity.Etudiant;
import com.example.etudiants.repository.DepartementRepository;
import com.example.etudiants.repository.EtudiantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;

/**
 * Q1: Main Spring Boot Application
 * Initializes sample data on startup
 */
@SpringBootApplication
public class EtudiantsApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(EtudiantsApiApplication.class, args);
    }

    /**
     * Initialize sample departments and students
     */
    @Bean
    CommandLineRunner initData(DepartementRepository deptRepo, EtudiantRepository etudiantRepo) {
        return args -> {
            if (deptRepo.count() == 0) {
                // Create departments
                Departement informatique = deptRepo.save(
                    Departement.builder().nom("Informatique").build()
                );
                Departement mathematiques = deptRepo.save(
                    Departement.builder().nom("Mathématiques").build()
                );
                Departement physique = deptRepo.save(
                    Departement.builder().nom("Physique").build()
                );

                // Create students
                if (etudiantRepo.count() == 0) {
                    etudiantRepo.save(Etudiant.builder()
                        .cin("12345678")
                        .nom("Ahmed Ben Ali")
                        .dateNaissance(LocalDate.of(2002, 3, 15))
                        .email("ahmed.benali@univ.tn")
                        .anneePremiereInscription(2020)
                        .departement(informatique)
                        .build());

                    etudiantRepo.save(Etudiant.builder()
                        .cin("23456789")
                        .nom("Sarra Mansouri")
                        .dateNaissance(LocalDate.of(2001, 7, 22))
                        .email("sarra.mansouri@univ.tn")
                        .anneePremiereInscription(2019)
                        .departement(mathematiques)
                        .build());

                    etudiantRepo.save(Etudiant.builder()
                        .cin("34567890")
                        .nom("Mohamed Trabelsi")
                        .dateNaissance(LocalDate.of(2000, 11, 5))
                        .email("mohamed.trabelsi@univ.tn")
                        .anneePremiereInscription(2018)
                        .departement(physique)
                        .build());

                    etudiantRepo.save(Etudiant.builder()
                        .cin("45678901")
                        .nom("Ines Chaabane")
                        .dateNaissance(LocalDate.of(2002, 1, 30))
                        .email("ines.chaabane@univ.tn")
                        .anneePremiereInscription(2020)
                        .departement(informatique)
                        .build());

                    etudiantRepo.save(Etudiant.builder()
                        .cin("56789012")
                        .nom("Youssef Gharbi")
                        .dateNaissance(LocalDate.of(2001, 9, 18))
                        .email("youssef.gharbi@univ.tn")
                        .anneePremiereInscription(2019)
                        .departement(mathematiques)
                        .build());
                }
            }
        };
    }
}
