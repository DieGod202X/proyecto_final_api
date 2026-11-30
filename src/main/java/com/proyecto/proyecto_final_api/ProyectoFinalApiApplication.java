package com.proyecto.proyecto_final_api;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "API REST Tienda de Videojuegos - Consolas y Juegos",
                version = "1.0",
                description = "Evaluación 3: Persistencia Maestro-Detalle con Cascade, Seguridad JWT y Documentación Semántica OpenAPI"
        )
)
@SecurityScheme(
        name = "bearerAuth",
        description = "Ingresa el token JWT obtenido en /api/v1/auth/login",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class ProyectoFinalApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProyectoFinalApiApplication.class, args);
    }
}
