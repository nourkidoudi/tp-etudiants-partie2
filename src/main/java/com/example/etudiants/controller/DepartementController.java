package com.example.etudiants.controller;

import com.example.etudiants.dto.DepartementDTO;
import com.example.etudiants.exception.ResourceNotFoundException;
import com.example.etudiants.service.DepartementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Q10: Complete CRUD endpoints for Departement
 * Q12: Swagger documentation
 */
@RestController
@RequestMapping("/api/departements")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Tag(name = "Departement Management", description = "API for department management operations")
public class DepartementController {

    private final DepartementService departementService;

    @GetMapping
    @Operation(summary = "List all departments")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Departments retrieved successfully")
    })
    public ResponseEntity<List<DepartementDTO>> getAll() {
        return ResponseEntity.ok(departementService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get department by ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Department found"),
        @ApiResponse(responseCode = "404", description = "Department not found")
    })
    public ResponseEntity<DepartementDTO> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(departementService.findById(id));
        } catch (RuntimeException e) {
            throw new ResourceNotFoundException("Department not found with id: " + id);
        }
    }

    @PostMapping
    @Operation(summary = "Create a new department")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Department created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public ResponseEntity<DepartementDTO> create(@RequestBody DepartementDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(departementService.save(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing department")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Department updated successfully"),
        @ApiResponse(responseCode = "404", description = "Department not found")
    })
    public ResponseEntity<DepartementDTO> update(@PathVariable Long id, @RequestBody DepartementDTO dto) {
        try {
            return ResponseEntity.ok(departementService.update(id, dto));
        } catch (RuntimeException e) {
            throw new ResourceNotFoundException("Department not found with id: " + id);
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a department")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Department deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Department not found")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            departementService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            throw new ResourceNotFoundException("Department not found with id: " + id);
        }
    }
}
