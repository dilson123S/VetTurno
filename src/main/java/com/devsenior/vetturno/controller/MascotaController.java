package com.devsenior.vetturno.controller;

import com.devsenior.vetturno.dto.MascotaDTO;
import com.devsenior.vetturno.dto.MascotaRequest;
import com.devsenior.vetturno.service.MascotaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mascotas")
@SecurityRequirement(name = "bearerAuth")
public class MascotaController {
    private final MascotaService service;

    public MascotaController(MascotaService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Registrar mascota")
    public ResponseEntity<MascotaDTO> crear(@Valid @RequestBody MascotaRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(datos));
    }

    @GetMapping
    @Operation(summary = "Listar mascotas")
    public ResponseEntity<List<MascotaDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }
}
