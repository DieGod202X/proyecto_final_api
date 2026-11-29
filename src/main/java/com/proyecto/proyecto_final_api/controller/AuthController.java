package com.proyecto.proyecto_final_api.controller;

import com.proyecto.proyecto_final_api.dto.AuthResponse;
import com.proyecto.proyecto_final_api.dto.LoginRequest;
import com.proyecto.proyecto_final_api.dto.RegisterRequest;
import com.proyecto.proyecto_final_api.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "1. Autenticación (Público)", description = "Registro de usuarios e inicio de sesión con generación de token JWT")
public class AuthController {

    private final AuthService authService;

    @Operation(
            summary = "Registrar un nuevo usuario",
            description = "Crea un usuario con contraseña encriptada con BCrypt (rol USER o ADMIN) y devuelve su token JWT."
    )
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
    }

    @Operation(
            summary = "Iniciar sesión (Login)",
            description = "Autentica al usuario con email y contraseña y devuelve un Bearer Token JWT válido."
    )
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
