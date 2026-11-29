package com.proyecto.proyecto_final_api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryRequest {

    @Schema(description = "Nombre único de la categoría", example = "Backend & APIs")
    @NotBlank(message = "El nombre de la categoría es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    private String name;

    @Schema(description = "Descripción de la categoría", example = "Recursos sobre desarrollo de APIs REST, microservicios y seguridad")
    @Size(max = 500, message = "La descripción no puede exceder los 500 caracteres")
    private String description;
}
