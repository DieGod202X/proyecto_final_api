package com.proyecto.proyecto_final_api.repository;

import com.proyecto.proyecto_final_api.model.Juego;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JuegoRepository extends JpaRepository<Juego, Long> {
    List<Juego> findByConsolaId(Long consolaId);
}
