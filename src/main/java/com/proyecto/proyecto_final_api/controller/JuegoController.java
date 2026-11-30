package com.proyecto.proyecto_final_api.controller;

import com.proyecto.proyecto_final_api.dto.JuegoRequest;
import com.proyecto.proyecto_final_api.dto.JuegoResponse;
import com.proyecto.proyecto_final_api.service.JuegoService;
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
@RequestMapping("/api/v1/juegos")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Juegos (Detalle)", description = "Gestión individual de videojuegos vinculados a una consola")
public class JuegoController {

    private final JuegoService juegoService;

    @Operation(summary = "Listar videojuegos", description = "Lista todos los videojuegos o filtra por ID de consola.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "200 OK - Catálogo de juegos obtenido"),
            @ApiResponse(responseCode = "401", description = "401 Unauthorized - Token JWT ausente o inválido"),
            @ApiResponse(responseCode = "403", description = "403 Forbidden - Acceso denegado")
    })
    @GetMapping
    public ResponseEntity<List<JuegoResponse>> getAll(
            @Parameter(description = "Filtrar opcionalmente por ID de consola", example = "1")
            @RequestParam(required = false) Long consolaId
    ) {
        return ResponseEntity.ok(juegoService.findAll(consolaId));
    }

    @Operation(summary = "Obtener videojuego por ID", description = "Consulta los detalles de un juego específico.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "200 OK - Juego encontrado"),
            @ApiResponse(responseCode = "401", description = "401 Unauthorized - Token JWT ausente o inválido"),
            @ApiResponse(responseCode = "403", description = "403 Forbidden - Acceso denegado"),
            @ApiResponse(responseCode = "404", description = "404 Not Found - Juego no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<JuegoResponse> getById(
            @Parameter(description = "ID numérico del videojuego", example = "1", required = true)
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(juegoService.findById(id));
    }

    @Operation(summary = "Registrar nuevo videojuego", description = "Agrega un videojuego asociándolo a una consola existente mediante consolaId.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "201 Created - Videojuego registrado"),
            @ApiResponse(responseCode = "400", description = "400 Bad Request - Datos inválidos"),
            @ApiResponse(responseCode = "401", description = "401 Unauthorized - Token JWT ausente o inválido"),
            @ApiResponse(responseCode = "403", description = "403 Forbidden - Acceso denegado"),
            @ApiResponse(responseCode = "404", description = "404 Not Found - La consola indicada no existe")
    })
    @PostMapping
    public ResponseEntity<JuegoResponse> create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del videojuego y ID de consola destino",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = JuegoRequest.class),
                            examples = @ExampleObject(
                                    name = "Nuevo Videojuego",
                                    value = """
                                            {
                                              "titulo": "Horizon Forbidden West",
                                              "genero": "RPG de Acción",
                                              "precio": 1199.00,
                                              "stock": 12,
                                              "consolaId": 1
                                            }
                                            """
                            )
                    )
            )
            @Valid @RequestBody JuegoRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(juegoService.create(request));
    }

    @Operation(summary = "Actualizar videojuego", description = "Modifica precio, stock, título o consola de un videojuego existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "200 OK - Videojuego actualizado"),
            @ApiResponse(responseCode = "400", description = "400 Bad Request - Datos inválidos"),
            @ApiResponse(responseCode = "401", description = "401 Unauthorized - Token JWT ausente o inválido"),
            @ApiResponse(responseCode = "403", description = "403 Forbidden - Acceso denegado"),
            @ApiResponse(responseCode = "404", description = "404 Not Found - Juego o consola no encontrados")
    })
    @PutMapping("/{id}")
    public ResponseEntity<JuegoResponse> update(
            @Parameter(description = "ID del videojuego a actualizar", example = "1", required = true)
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos actualizados del videojuego",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = JuegoRequest.class),
                            examples = @ExampleObject(
                                    name = "Actualizar Videojuego",
                                    value = """
                                            {
                                              "titulo": "Horizon Forbidden West Complete Edition",
                                              "genero": "RPG de Acción",
                                              "precio": 1299.00,
                                              "stock": 8,
                                              "consolaId": 1
                                            }
                                            """
                            )
                    )
            )
            @Valid @RequestBody JuegoRequest request
    ) {
        return ResponseEntity.ok(juegoService.update(id, request));
    }

    @Operation(summary = "Eliminar videojuego", description = "Elimina un videojuego del catálogo. Requiere rol ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "200 OK - Videojuego eliminado"),
            @ApiResponse(responseCode = "401", description = "401 Unauthorized - Token JWT ausente o inválido"),
            @ApiResponse(responseCode = "403", description = "403 Forbidden - Requiere rol ADMIN"),
            @ApiResponse(responseCode = "404", description = "404 Not Found - Videojuego no encontrado")
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID del videojuego a eliminar", example = "1", required = true)
            @PathVariable Long id
    ) {
        juegoService.delete(id);
        return ResponseEntity.ok().build();
    }
}
