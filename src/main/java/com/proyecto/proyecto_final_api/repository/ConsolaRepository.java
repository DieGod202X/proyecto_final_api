package com.proyecto.proyecto_final_api.repository;

import com.proyecto.proyecto_final_api.model.Consola;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsolaRepository extends JpaRepository<Consola, Long> {
    boolean existsByNombreIgnoreCase(String nombre);
}
