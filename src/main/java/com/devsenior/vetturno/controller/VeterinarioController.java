package com.devsenior.vetturno.controller;

import com.devsenior.vetturno.dto.VeterinarioDTO;
import com.devsenior.vetturno.dto.VeterinarioRequest;
import com.devsenior.vetturno.service.VeterinarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veterinarios")
@SecurityRequirement(name = "bearerAuth")
public class VeterinarioController {
    private final VeterinarioService service;

    public VeterinarioController(VeterinarioService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Registrar veterinario (ADMIN)")
    public ResponseEntity<VeterinarioDTO> crear(@Valid @RequestBody VeterinarioRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(datos));
    }

    @GetMapping
    @Operation(summary = "Listar veterinarios")
    public ResponseEntity<List<VeterinarioDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }
}
