package com.proyecto.proyecto_final_api.dto;

public record JuegoResponse(
        Long id,
        String titulo,
        String genero,
        Double precio,
        Integer stock,
        Long consolaId,
        String consolaNombre
) {}
