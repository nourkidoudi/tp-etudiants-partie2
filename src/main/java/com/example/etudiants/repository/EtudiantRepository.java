package com.example.etudiants.repository;

import com.example.etudiants.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    /**
     * Q9: Custom query to find students by first registration year
     */
    List<Etudiant> findByAnneePremiereInscription(Integer anneePremiereInscription);
}
