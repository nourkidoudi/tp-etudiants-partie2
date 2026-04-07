package com.example.etudiants.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EtudiantDTO {
    private Long id;
    private String cin;
    private String nom;
    private LocalDate dateNaissance;
    private String email;
    private Integer anneePremiereInscription;
    private Integer age;
    private Long departementId;
    private String departementNom;
}
