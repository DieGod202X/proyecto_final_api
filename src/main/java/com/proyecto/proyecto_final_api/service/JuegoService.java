package com.proyecto.proyecto_final_api.service;

import com.proyecto.proyecto_final_api.dto.JuegoRequest;
import com.proyecto.proyecto_final_api.dto.JuegoResponse;
import com.proyecto.proyecto_final_api.model.Consola;
import com.proyecto.proyecto_final_api.model.Juego;
import com.proyecto.proyecto_final_api.repository.ConsolaRepository;
import com.proyecto.proyecto_final_api.repository.JuegoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JuegoService {

    private final JuegoRepository juegoRepository;
    private final ConsolaRepository consolaRepository;

    @Transactional(readOnly = true)
    public List<JuegoResponse> findAll(Long consolaId) {
        List<Juego> list = (consolaId != null)
                ? juegoRepository.findByConsolaId(consolaId)
                : juegoRepository.findAll();
        return list.stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public JuegoResponse findById(Long id) {
        Juego juego = juegoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Juego no encontrado con ID: " + id));
        return toResponse(juego);
    }

    @Transactional
    public JuegoResponse create(JuegoRequest request) {
        Consola consola = consolaRepository.findById(request.consolaId())
                .orElseThrow(() -> new EntityNotFoundException("No se puede registrar el juego: Consola no encontrada con ID: " + request.consolaId()));

        Juego juego = Juego.builder()
                .titulo(request.titulo().trim())
                .genero(request.genero().trim())
                .precio(request.precio())
                .stock(request.stock())
                .consola(consola)
                .build();

        return toResponse(juegoRepository.save(juego));
    }

    @Transactional
    public JuegoResponse update(Long id, JuegoRequest request) {
        Juego juego = juegoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Juego no encontrado con ID: " + id));

        Consola consola = consolaRepository.findById(request.consolaId())
                .orElseThrow(() -> new EntityNotFoundException("Consola no encontrada con ID: " + request.consolaId()));

        juego.setTitulo(request.titulo().trim());
        juego.setGenero(request.genero().trim());
        juego.setPrecio(request.precio());
        juego.setStock(request.stock());
        juego.setConsola(consola);

        return toResponse(juegoRepository.save(juego));
    }

    @Transactional
    public void delete(Long id) {
        if (!juegoRepository.existsById(id)) {
            throw new EntityNotFoundException("Juego no encontrado con ID: " + id);
        }
        juegoRepository.deleteById(id);
    }

    private JuegoResponse toResponse(Juego j) {
        return new JuegoResponse(
                j.getId(),
                j.getTitulo(),
                j.getGenero(),
                j.getPrecio(),
                j.getStock(),
                j.getConsola().getId(),
                j.getConsola().getNombre()
        );
    }
}
