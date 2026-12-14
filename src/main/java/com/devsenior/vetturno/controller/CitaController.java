package com.devsenior.vetturno.controller;

import com.devsenior.vetturno.dto.CitaDTO;
import com.devsenior.vetturno.dto.CitaRequest;
import com.devsenior.vetturno.service.CitaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
@SecurityRequirement(name = "bearerAuth")
public class CitaController {
    private final CitaService service;

    public CitaController(CitaService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Agendar una cita")
    public ResponseEntity<CitaDTO> crear(@Valid @RequestBody CitaRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(datos));
    }

    @GetMapping
    @Operation(summary = "Consultar la agenda por fecha y hora")
    public ResponseEntity<List<CitaDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/veterinario/{id}")
    @Operation(summary = "Consultar la agenda de un veterinario")
    public ResponseEntity<List<CitaDTO>> porVeterinario(@PathVariable Long id) {
        return ResponseEntity.ok(service.porVeterinario(id));
    }
}
