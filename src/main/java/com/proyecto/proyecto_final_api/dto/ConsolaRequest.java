package com.proyecto.proyecto_final_api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record ConsolaRequest(
        @NotBlank(message = "El nombre de la consola es obligatorio")
        String nombre,

        @NotBlank(message = "El fabricante es obligatorio")
        String fabricante,

        @NotNull(message = "El año de lanzamiento es obligatorio")
        @Min(value = 1972, message = "El año debe ser válido (mínimo 1972)")
        @Max(value = 2030, message = "El año no puede superar 2030")
        Integer anioLanzamiento,

        @Valid
        List<JuegoDetailRequest> juegos
) {}
