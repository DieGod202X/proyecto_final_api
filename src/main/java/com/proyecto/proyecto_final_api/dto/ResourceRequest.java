package com.proyecto.proyecto_final_api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResourceRequest {

    @Schema(description = "Título del recurso", example = "Guía oficial de Spring Security 6 con JWT")
    @NotBlank(message = "El título del recurso es obligatorio")
    @Size(min = 3, max = 150, message = "El título debe tener entre 3 y 150 caracteres")
    private String title;

    @Schema(description = "Descripción detallada del recurso", example = "Documentación completa sobre filtros stateless y RBAC en Spring Boot 3")
    @NotBlank(message = "La descripción del recurso es obligatoria")
    @Size(min = 5, max = 1000, message = "La descripción debe tener entre 5 y 1000 caracteres")
    private String description;

    @Schema(description = "URL o enlace de referencia del recurso", example = "https://docs.spring.io/spring-security/reference/")
    @Size(max = 500, message = "La URL no puede exceder los 500 caracteres")
    private String url;

    @Schema(description = "Tipo de recurso (DOCUMENTACION, VIDEO, CURSO, REPOSITORIO)", example = "DOCUMENTACION")
    @Size(max = 50, message = "El tipo no puede exceder los 50 caracteres")
    private String type;

    @Schema(description = "Indica si el recurso está activo", example = "true")
    private Boolean active;

    @Schema(description = "ID de la categoría a la que pertenece el recurso", example = "1")
    @NotNull(message = "El categoryId es obligatorio")
    private Long categoryId;
}
