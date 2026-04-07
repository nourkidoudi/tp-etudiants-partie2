package com.example.etudiants.service;

import com.example.etudiants.dto.DepartementDTO;
import com.example.etudiants.mapper.DepartementMapper;
import com.example.etudiants.repository.DepartementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartementService {

    private final DepartementRepository departementRepository;
    private final DepartementMapper departementMapper;

    /**
     * Q13: @Cacheable - cached read operation
     */
    @Cacheable(value = "departements")
    public List<DepartementDTO> findAll() {
        return departementRepository.findAll()
                .stream()
                .map(departementMapper::toDTO)
                .collect(Collectors.toList());
    }

    public DepartementDTO findById(Long id) {
        return departementRepository.findById(id)
                .map(departementMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Departement not found with id: " + id));
    }

    /**
     * Q13: @CacheEvict - invalidates cache on write
     */
    @CacheEvict(value = "departements", allEntries = true)
    public DepartementDTO save(DepartementDTO dto) {
        var departement = departementMapper.toEntity(dto);
        var saved = departementRepository.save(departement);
        return departementMapper.toDTO(saved);
    }

    /**
     * Q13: @CacheEvict - invalidates cache on write
     */
    @CacheEvict(value = "departements", allEntries = true)
    public DepartementDTO update(Long id, DepartementDTO dto) {
        var departement = departementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Departement not found with id: " + id));
        departement.setNom(dto.getNom());
        var updated = departementRepository.save(departement);
        return departementMapper.toDTO(updated);
    }

    /**
     * Q13: @CacheEvict - invalidates cache on write
     */
    @CacheEvict(value = "departements", allEntries = true)
    public void delete(Long id) {
        departementRepository.deleteById(id);
    }
}
