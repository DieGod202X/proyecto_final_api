package com.proyecto.proyecto_final_api.controller;

import com.proyecto.proyecto_final_api.dto.AuthResponse;
import com.proyecto.proyecto_final_api.dto.LoginRequest;
import com.proyecto.proyecto_final_api.dto.RegisterRequest;
import com.proyecto.proyecto_final_api.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticación", description = "Registro de usuarios y generación de tokens JWT")
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "Registrar nuevo usuario", description = "Crea una cuenta con rol ADMIN o USER y devuelve su token JWT.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "201 Created - Usuario registrado exitosamente"),
            @ApiResponse(responseCode = "400", description = "400 Bad Request - Datos inválidos o correo duplicado")
    })
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos de registro del usuario",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = RegisterRequest.class),
                            examples = @ExampleObject(
                                    name = "Registro Admin",
                                    value = """
                                            {
                                              "name": "Diego Admin",
                                              "email": "admin@tienda.com",
                                              "password": "Password123!",
                                              "role": "ADMIN"
                                            }
                                            """
                            )
                    )
            )
            @Valid @RequestBody RegisterRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
    }

    @Operation(summary = "Iniciar sesión", description = "Autentica credenciales y devuelve el Bearer Token JWT.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "200 OK - Autenticación exitosa"),
            @ApiResponse(responseCode = "401", description = "401 Unauthorized - Credenciales incorrectas")
    })
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Credenciales de acceso",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = LoginRequest.class),
                            examples = @ExampleObject(
                                    name = "Login Admin",
                                    value = """
                                            {
                                              "email": "admin@tienda.com",
                                              "password": "Password123!"
                                            }
                                            """
                            )
                    )
            )
            @Valid @RequestBody LoginRequest request
    ) {
        return ResponseEntity.ok(authService.login(request));
    }
}
