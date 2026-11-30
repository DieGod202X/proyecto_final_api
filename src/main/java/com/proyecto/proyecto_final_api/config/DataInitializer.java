package com.proyecto.proyecto_final_api.config;

import com.proyecto.proyecto_final_api.model.Consola;
import com.proyecto.proyecto_final_api.model.Juego;
import com.proyecto.proyecto_final_api.model.Role;
import com.proyecto.proyecto_final_api.model.User;
import com.proyecto.proyecto_final_api.repository.ConsolaRepository;
import com.proyecto.proyecto_final_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ConsolaRepository consolaRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmail("admin@tienda.com")) {
            User admin = User.builder()
                    .name("Diego Admin")
                    .email("admin@tienda.com")
                    .password(passwordEncoder.encode("Password123!"))
                    .role(Role.ADMIN)
                    .build();
            userRepository.save(admin);
            log.info("Usuario ADMIN creado: admin@tienda.com / Password123!");
        }

        if (!userRepository.existsByEmail("user@tienda.com")) {
            User user = User.builder()
                    .name("Usuario Tienda")
                    .email("user@tienda.com")
                    .password(passwordEncoder.encode("User123!"))
                    .role(Role.USER)
                    .build();
            userRepository.save(user);
            log.info("Usuario USER creado: user@tienda.com / User123!");
        }

        if (consolaRepository.count() == 0) {
            Consola ps5 = Consola.builder()
                    .nombre("PlayStation 5")
                    .fabricante("Sony")
                    .anioLanzamiento(2020)
                    .build();

            ps5.addJuego(Juego.builder()
                    .titulo("God of War Ragnarök")
                    .genero("Acción-Aventura")
                    .precio(1399.00)
                    .stock(15)
                    .build());

            ps5.addJuego(Juego.builder()
                    .titulo("Marvel's Spider-Man 2")
                    .genero("Acción")
                    .precio(1499.00)
                    .stock(10)
                    .build());

            consolaRepository.save(ps5);
            log.info("Catálogo inicial de consolas y juegos registrado en cascada.");
        }
    }
}
