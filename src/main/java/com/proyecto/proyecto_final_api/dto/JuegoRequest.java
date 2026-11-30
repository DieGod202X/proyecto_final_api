package com.proyecto.proyecto_final_api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record JuegoRequest(
        @NotBlank(message = "El título del juego es obligatorio")
        String titulo,

        @NotBlank(message = "El género es obligatorio")
        String genero,

        @NotNull(message = "El precio es obligatorio")
        @Positive(message = "El precio debe ser mayor a 0")
        Double precio,

        @NotNull(message = "El stock es obligatorio")
        @Min(value = 0, message = "El stock no puede ser negativo")
        Integer stock,

        @NotNull(message = "El ID de la consola es obligatorio")
        Long consolaId
) {}
