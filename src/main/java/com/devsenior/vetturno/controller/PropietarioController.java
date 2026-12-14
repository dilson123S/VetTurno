package com.devsenior.vetturno.controller;

import com.devsenior.vetturno.dto.PropietarioDTO;
import com.devsenior.vetturno.dto.PropietarioRequest;
import com.devsenior.vetturno.service.PropietarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/propietarios")
@SecurityRequirement(name = "bearerAuth")
public class PropietarioController {
    private final PropietarioService service;

    public PropietarioController(PropietarioService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Registrar propietario")
    public ResponseEntity<PropietarioDTO> crear(@Valid @RequestBody PropietarioRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(datos));
    }

    @GetMapping
    @Operation(summary = "Listar propietarios")
    public ResponseEntity<List<PropietarioDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }
}
