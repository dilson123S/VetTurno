package com.devsenior.vetturno.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record MascotaRequest(
        @NotBlank(message = "El nombre es obligatorio") @Size(max = 100) String nombre,
        @NotBlank(message = "La especie es obligatoria") @Size(max = 60) String especie,
        @Size(max = 60) String raza,
        @NotNull(message = "Falta el propietario") @Positive Long propietarioId) {
}
