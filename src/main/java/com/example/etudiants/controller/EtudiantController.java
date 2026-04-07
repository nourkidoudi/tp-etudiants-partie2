package com.example.etudiants.controller;

import com.example.etudiants.dto.EtudiantDTO;
import com.example.etudiants.exception.ResourceNotFoundException;
import com.example.etudiants.service.EtudiantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Q10: Complete CRUD endpoints
 * Q12: Swagger documentation with @Operation and @ApiResponse
 */
@RestController
@RequestMapping("/api/etudiants")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Tag(name = "Etudiant Management", description = "API for student management operations")
public class EtudiantController {

    private final EtudiantService etudiantService;

    @GetMapping
    @Operation(summary = "List all students or filter by registration year",
               description = "Retrieve all students or filter by their first registration year")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Students retrieved successfully")
    })
    public ResponseEntity<List<EtudiantDTO>> getAll(
            @RequestParam(required = false) Integer annee) {
        if (annee != null) {
            return ResponseEntity.ok(etudiantService.findByAnneePremiereInscription(annee));
        }
        return ResponseEntity.ok(etudiantService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get student by ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Student found"),
        @ApiResponse(responseCode = "404", description = "Student not found")
    })
    public ResponseEntity<EtudiantDTO> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(etudiantService.findById(id));
        } catch (RuntimeException e) {
            throw new ResourceNotFoundException("Student not found with id: " + id);
        }
    }

    @PostMapping
    @Operation(summary = "Create a new student", description = "Create a new student record")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Student created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public ResponseEntity<EtudiantDTO> create(@RequestBody EtudiantDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(etudiantService.save(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing student")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Student updated successfully"),
        @ApiResponse(responseCode = "404", description = "Student not found")
    })
    public ResponseEntity<EtudiantDTO> update(@PathVariable Long id, @RequestBody EtudiantDTO dto) {
        try {
            return ResponseEntity.ok(etudiantService.update(id, dto));
        } catch (RuntimeException e) {
            throw new ResourceNotFoundException("Student not found with id: " + id);
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a student")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Student deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Student not found")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            etudiantService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            throw new ResourceNotFoundException("Student not found with id: " + id);
        }
    }
}
