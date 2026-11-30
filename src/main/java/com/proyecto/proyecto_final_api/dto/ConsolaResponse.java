package com.proyecto.proyecto_final_api.dto;

import java.util.List;

public record ConsolaResponse(
        Long id,
        String nombre,
        String fabricante,
        Integer anioLanzamiento,
        List<JuegoResponse> juegos
) {}
