package com.proyecto.proyecto_final_api.config;

import com.proyecto.proyecto_final_api.model.Category;
import com.proyecto.proyecto_final_api.model.Resource;
import com.proyecto.proyecto_final_api.model.Role;
import com.proyecto.proyecto_final_api.model.User;
import com.proyecto.proyecto_final_api.repository.CategoryRepository;
import com.proyecto.proyecto_final_api.repository.ResourceRepository;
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
    private final CategoryRepository categoryRepository;
    private final ResourceRepository resourceRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmail("admin@proyecto.com")) {
            User admin = User.builder()
                    .name("Administrador General")
                    .email("admin@proyecto.com")
                    .password(passwordEncoder.encode("Admin123!"))
                    .role(Role.ADMIN)
                    .build();
            userRepository.save(admin);
            log.info("Usuario ADMIN de prueba creado: admin@proyecto.com / Admin123!");
        }

        if (!userRepository.existsByEmail("user@proyecto.com")) {
            User user = User.builder()
                    .name("Usuario Estándar")
                    .email("user@proyecto.com")
                    .password(passwordEncoder.encode("User123!"))
                    .role(Role.USER)
                    .build();
            userRepository.save(user);
            log.info("Usuario USER de prueba creado: user@proyecto.com / User123!");
        }

        if (categoryRepository.count() == 0) {
            Category backend = Category.builder()
                    .name("Backend & Seguridad")
                    .description("Arquitectura de APIs REST, Spring Boot, JWT y control de acceso RBAC")
                    .build();
            backend = categoryRepository.save(backend);

            Category baseDatos = Category.builder()
                    .name("Bases de Datos")
                    .description("Modelado relacional, PostgreSQL, JPA e Hibernate")
                    .build();
            baseDatos = categoryRepository.save(baseDatos);

            resourceRepository.save(Resource.builder()
                    .title("Documentación Oficial de Spring Security")
                    .description("Guía de referencia para autenticación stateless con JWT y filtros personalizados")
                    .url("https://docs.spring.io/spring-security/reference/")
                    .type("DOCUMENTACION")
                    .active(true)
                    .category(backend)
                    .build());

            resourceRepository.save(Resource.builder()
                    .title("Manual de PostgreSQL 16")
                    .description("Referencia de consultas SQL, índices, claves foráneas y transacciones")
                    .url("https://www.postgresql.org/docs/")
                    .type("DOCUMENTACION")
                    .active(true)
                    .category(baseDatos)
                    .build());

            log.info("Categorías y recursos iniciales cargados correctamente.");
        }
    }
}
