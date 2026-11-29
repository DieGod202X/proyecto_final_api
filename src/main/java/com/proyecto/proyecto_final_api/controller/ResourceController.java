package com.proyecto.proyecto_final_api.controller;

import com.proyecto.proyecto_final_api.dto.ResourceRequest;
import com.proyecto.proyecto_final_api.dto.ResourceResponse;
import com.proyecto.proyecto_final_api.service.ResourceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/resources")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "3. Recursos (CRUD + RBAC)", description = "Gestión de recursos asociados a una categoría. Lectura y creación permitidas a usuarios autenticados (USER/ADMIN); edición y borrado exclusivos de ADMIN.")
public class ResourceController {

    private final ResourceService resourceService;

    @Operation(summary = "Listar todos los recursos o filtrar por categoría (USER, ADMIN)")
    @GetMapping
    public ResponseEntity<List<ResourceResponse>> getAllResources(
            @RequestParam(required = false) Long categoryId) {
        return ResponseEntity.ok(resourceService.findAll(categoryId));
    }

    @Operation(summary = "Obtener un recurso por su ID (USER, ADMIN)")
    @GetMapping("/{id}")
    public ResponseEntity<ResourceResponse> getResourceById(@PathVariable Long id) {
        return ResponseEntity.ok(resourceService.findById(id));
    }

    @Operation(summary = "Crear un nuevo recurso asociado a una categoría (USER, ADMIN)")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @PostMapping
    public ResponseEntity<ResourceResponse> createResource(@Valid @RequestBody ResourceRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(resourceService.create(request));
    }

    @Operation(summary = "Actualizar un recurso existente (Solo ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<ResourceResponse> updateResource(
            @PathVariable Long id,
            @Valid @RequestBody ResourceRequest request) {
        return ResponseEntity.ok(resourceService.update(id, request));
    }

    @Operation(summary = "Eliminar un recurso por ID (Solo ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResource(@PathVariable Long id) {
        resourceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
