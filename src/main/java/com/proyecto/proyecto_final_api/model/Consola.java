package com.proyecto.proyecto_final_api.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "consolas")
@SuppressWarnings("JpaDataSourceORMInspection")
public class Consola {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nombre;

    @Column(nullable = false)
    private String fabricante;

    @Column(nullable = false)
    private Integer anioLanzamiento;

    @Builder.Default
    @OneToMany(mappedBy = "consola", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Juego> juegos = new ArrayList<>();

    public void addJuego(Juego juego) {
        juegos.add(juego);
        juego.setConsola(this);
    }
}
