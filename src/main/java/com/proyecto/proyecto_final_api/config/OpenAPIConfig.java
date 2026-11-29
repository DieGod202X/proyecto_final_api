package com.proyecto.proyecto_final_api.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Proyecto Final - API REST Segura (JWT & RBAC)",
                version = "1.0.0",
                description = "API RESTful documentada con OpenAPI 3 / Swagger, autenticación stateless con JWT, encriptación BCrypt, control de acceso basado en roles (USER / ADMIN) y manejo global de errores.",
                contact = @Contact(
                        name = "Proyecto Final Backend",
                        email = "admin@proyecto.com"
                )
        ),
        security = {
                @SecurityRequirement(name = "bearerAuth")
        }
)
@SecurityScheme(
        name = "bearerAuth",
        description = "Pega aquí tu token JWT obtenido en /api/v1/auth/login o /api/v1/auth/register (sin la palabra Bearer).",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class OpenAPIConfig {
}
