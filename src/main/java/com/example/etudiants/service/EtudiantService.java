package com.example.etudiants.service;

import com.example.etudiants.dto.EtudiantDTO;
import com.example.etudiants.entity.Etudiant;
import com.example.etudiants.mapper.EtudiantMapper;
import com.example.etudiants.repository.EtudiantRepository;
import com.example.etudiants.repository.DepartementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Q8: Service layer with business logic
 * Q13: Caching enabled for read operations
 */
@Service
@RequiredArgsConstructor
public class EtudiantService {

    private final EtudiantRepository etudiantRepository;
    private final DepartementRepository departementRepository;
    private final EtudiantMapper etudiantMapper;

    /**
     * Q13: @Cacheable - cached read operation
     */
    @Cacheable(value = "etudiants")
    public List<EtudiantDTO> findAll() {
        return etudiantRepository.findAll()
                .stream()
                .map(etudiantMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Q9: Find students by first registration year
     */
    @Cacheable(value = "etudiants_by_year", key = "#annee")
    public List<EtudiantDTO> findByAnneePremiereInscription(Integer annee) {
        return etudiantRepository.findByAnneePremiereInscription(annee)
                .stream()
                .map(etudiantMapper::toDTO)
                .collect(Collectors.toList());
    }

    public EtudiantDTO findById(Long id) {
        return etudiantRepository.findById(id)
                .map(etudiantMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Etudiant not found with id: " + id));
    }

    /**
     * Q13: @CacheEvict - invalidates cache on write
     */
    @CacheEvict(value = {"etudiants", "etudiants_by_year"}, allEntries = true)
    public EtudiantDTO save(EtudiantDTO dto) {
        Etudiant etudiant = etudiantMapper.toEntity(dto);
        if (dto.getDepartementId() != null) {
            var dept = departementRepository.findById(dto.getDepartementId())
                    .orElseThrow(() -> new RuntimeException("Departement not found"));
            etudiant.setDepartement(dept);
        }
        Etudiant saved = etudiantRepository.save(etudiant);
        return etudiantMapper.toDTO(saved);
    }

    /**
     * Q13: @CacheEvict - invalidates cache on write
     */
    @CacheEvict(value = {"etudiants", "etudiants_by_year"}, allEntries = true)
    public EtudiantDTO update(Long id, EtudiantDTO dto) {
        Etudiant etudiant = etudiantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Etudiant not found with id: " + id));
        
        etudiant.setCin(dto.getCin());
        etudiant.setNom(dto.getNom());
        etudiant.setDateNaissance(dto.getDateNaissance());
        etudiant.setEmail(dto.getEmail());
        etudiant.setAnneePremiereInscription(dto.getAnneePremiereInscription());
        
        if (dto.getDepartementId() != null) {
            var dept = departementRepository.findById(dto.getDepartementId())
                    .orElseThrow(() -> new RuntimeException("Departement not found"));
            etudiant.setDepartement(dept);
        }
        
        Etudiant updated = etudiantRepository.save(etudiant);
        return etudiantMapper.toDTO(updated);
    }

    /**
     * Q13: @CacheEvict - invalidates cache on write
     */
    @CacheEvict(value = {"etudiants", "etudiants_by_year"}, allEntries = true)
    public void delete(Long id) {
        etudiantRepository.deleteById(id);
    }
}