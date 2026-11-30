package com.proyecto.proyecto_final_api.controller;

import com.proyecto.proyecto_final_api.dto.ConsolaRequest;
import com.proyecto.proyecto_final_api.dto.ConsolaResponse;
import com.proyecto.proyecto_final_api.service.ConsolaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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
@RequestMapping("/api/v1/consolas")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Consolas (Maestro)", description = "Gestión de consolas y persistencia en cascada de su catálogo de juegos")
public class ConsolaController {

    private final ConsolaService consolaService;

    @Operation(summary = "Listar todas las consolas", description = "Obtiene el catálogo completo de consolas junto con sus juegos asociados.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "200 OK - Lista de consolas obtenida correctamente"),
            @ApiResponse(responseCode = "401", description = "401 Unauthorized - Token JWT ausente o inválido"),
            @ApiResponse(responseCode = "403", description = "403 Forbidden - Acceso denegado")
    })
    @GetMapping
    public ResponseEntity<List<ConsolaResponse>> getAll() {
        return ResponseEntity.ok(consolaService.findAll());
    }

    @Operation(summary = "Obtener consola por ID", description = "Consulta el detalle de una consola específica y sus juegos.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "200 OK - Consola encontrada"),
            @ApiResponse(responseCode = "401", description = "401 Unauthorized - Token JWT ausente o inválido"),
            @ApiResponse(responseCode = "403", description = "403 Forbidden - Acceso denegado"),
            @ApiResponse(responseCode = "404", description = "404 Not Found - No existe una consola con el ID especificado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ConsolaResponse> getById(
            @Parameter(description = "ID numérico de la consola", example = "1", required = true)
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(consolaService.findById(id));
    }

    @Operation(summary = "Registrar consola con juegos (Maestro-Detalle)", description = "Crea una consola y persiste automáticamente sus juegos anidados mediante Cascade. Requiere rol ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "201 Created - Consola y juegos registrados en cascada"),
            @ApiResponse(responseCode = "400", description = "400 Bad Request - Datos de entrada inválidos"),
            @ApiResponse(responseCode = "401", description = "401 Unauthorized - Token JWT ausente o inválido"),
            @ApiResponse(responseCode = "403", description = "403 Forbidden - Requiere rol ADMIN")
    })
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ConsolaResponse> create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "JSON Maestro-Detalle de la consola con su lista anidada de juegos",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = ConsolaRequest.class),
                            examples = @ExampleObject(
                                    name = "Ejemplo Consola con Juegos",
                                    value = """
                                            {
                                              "nombre": "PlayStation 5",
                                              "fabricante": "Sony",
                                              "anioLanzamiento": 2020,
                                              "juegos": [
                                                {
                                                  "titulo": "God of War Ragnarök",
                                                  "genero": "Acción-Aventura",
                                                  "precio": 1399.00,
                                                  "stock": 15
                                                },
                                                {
                                                  "titulo": "Marvel's Spider-Man 2",
                                                  "genero": "Acción",
                                                  "precio": 1499.00,
                                                  "stock": 10
                                                }
                                              ]
                                            }
                                            """
                            )
                    )
            )
            @Valid @RequestBody ConsolaRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(consolaService.create(request));
    }

    @Operation(summary = "Actualizar consola y sus juegos", description = "Actualiza los datos de una consola existente y sincroniza su lista de juegos. Requiere rol ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "200 OK - Consola actualizada correctamente"),
            @ApiResponse(responseCode = "400", description = "400 Bad Request - Datos inválidos"),
            @ApiResponse(responseCode = "401", description = "401 Unauthorized - Token JWT ausente o inválido"),
            @ApiResponse(responseCode = "403", description = "403 Forbidden - Requiere rol ADMIN"),
            @ApiResponse(responseCode = "404", description = "404 Not Found - Consola no encontrada")
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ConsolaResponse> update(
            @Parameter(description = "ID de la consola a actualizar", example = "1", required = true)
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "JSON Maestro-Detalle actualizado",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = ConsolaRequest.class),
                            examples = @ExampleObject(
                                    name = "Actualizar Consola",
                                    value = """
                                            {
                                              "nombre": "PlayStation 5 Slim",
                                              "fabricante": "Sony",
                                              "anioLanzamiento": 2023,
                                              "juegos": [
                                                {
                                                  "titulo": "Astro Bot",
                                                  "genero": "Plataformas",
                                                  "precio": 1299.00,
                                                  "stock": 20
                                                }
                                              ]
                                            }
                                            """
                            )
                    )
            )
            @Valid @RequestBody ConsolaRequest request
    ) {
        return ResponseEntity.ok(consolaService.update(id, request));
    }

    @Operation(summary = "Eliminar consola", description = "Elimina una consola y en cascada todos sus juegos asociados. Requiere rol ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "200 OK - Consola eliminada correctamente"),
            @ApiResponse(responseCode = "401", description = "401 Unauthorized - Token JWT ausente o inválido"),
            @ApiResponse(responseCode = "403", description = "403 Forbidden - Requiere rol ADMIN"),
            @ApiResponse(responseCode = "404", description = "404 Not Found - Consola no encontrada")
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID de la consola a eliminar", example = "1", required = true)
            @PathVariable Long id
    ) {
        consolaService.delete(id);
        return ResponseEntity.ok().build();
    }
}
