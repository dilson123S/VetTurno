package com.devsenior.vetturno.controller;

import com.devsenior.vetturno.dto.AuthResponse;
import com.devsenior.vetturno.dto.LoginRequest;
import com.devsenior.vetturno.dto.RegistroRequest;
import com.devsenior.vetturno.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    @Operation(summary = "Registrar una cuenta con rol USER")
    public ResponseEntity<AuthResponse> registrar(@Valid @RequestBody RegistroRequest datos) {
        return ResponseEntity.ok(service.registrar(datos));
    }

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión y obtener un JWT")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest datos) {
        return ResponseEntity.ok(service.login(datos));
    }
}
