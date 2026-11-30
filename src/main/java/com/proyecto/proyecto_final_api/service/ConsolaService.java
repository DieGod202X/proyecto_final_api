package com.proyecto.proyecto_final_api.service;

import com.proyecto.proyecto_final_api.dto.ConsolaRequest;
import com.proyecto.proyecto_final_api.dto.ConsolaResponse;
import com.proyecto.proyecto_final_api.dto.JuegoDetailRequest;
import com.proyecto.proyecto_final_api.dto.JuegoResponse;
import com.proyecto.proyecto_final_api.model.Consola;
import com.proyecto.proyecto_final_api.model.Juego;
import com.proyecto.proyecto_final_api.repository.ConsolaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConsolaService {

    private final ConsolaRepository consolaRepository;

    @Transactional(readOnly = true)
    public List<ConsolaResponse> findAll() {
        return consolaRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public ConsolaResponse findById(Long id) {
        Consola consola = consolaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Consola no encontrada con ID: " + id));
        return toResponse(consola);
    }

    @Transactional
    public ConsolaResponse create(ConsolaRequest request) {
        if (consolaRepository.existsByNombreIgnoreCase(request.nombre().trim())) {
            throw new DataIntegrityViolationException("Ya existe una consola registrada con el nombre: " + request.nombre());
        }

        Consola consola = Consola.builder()
                .nombre(request.nombre().trim())
                .fabricante(request.fabricante().trim())
                .anioLanzamiento(request.anioLanzamiento())
                .build();

        if (request.juegos() != null) {
            for (JuegoDetailRequest jReq : request.juegos()) {
                Juego juego = Juego.builder()
                        .titulo(jReq.titulo().trim())
                        .genero(jReq.genero().trim())
                        .precio(jReq.precio())
                        .stock(jReq.stock())
                        .build();
                consola.addJuego(juego);
            }
        }

        return toResponse(consolaRepository.save(consola));
    }

    @Transactional
    public ConsolaResponse update(Long id, ConsolaRequest request) {
        Consola consola = consolaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Consola no encontrada con ID: " + id));

        consola.setNombre(request.nombre().trim());
        consola.setFabricante(request.fabricante().trim());
        consola.setAnioLanzamiento(request.anioLanzamiento());

        if (request.juegos() != null) {
            consola.getJuegos().clear();
            for (JuegoDetailRequest jReq : request.juegos()) {
                Juego juego = Juego.builder()
                        .titulo(jReq.titulo().trim())
                        .genero(jReq.genero().trim())
                        .precio(jReq.precio())
                        .stock(jReq.stock())
                        .build();
                consola.addJuego(juego);
            }
        }

        return toResponse(consolaRepository.save(consola));
    }

    @Transactional
    public void delete(Long id) {
        if (!consolaRepository.existsById(id)) {
            throw new EntityNotFoundException("Consola no encontrada con ID: " + id);
        }
        consolaRepository.deleteById(id);
    }

    private ConsolaResponse toResponse(Consola c) {
        List<JuegoResponse> juegosDto = c.getJuegos().stream()
                .map(j -> new JuegoResponse(
                        j.getId(),
                        j.getTitulo(),
                        j.getGenero(),
                        j.getPrecio(),
                        j.getStock(),
                        c.getId(),
                        c.getNombre()
                ))
                .toList();

        return new ConsolaResponse(
                c.getId(),
                c.getNombre(),
                c.getFabricante(),
                c.getAnioLanzamiento(),
                juegosDto
        );
    }
}
