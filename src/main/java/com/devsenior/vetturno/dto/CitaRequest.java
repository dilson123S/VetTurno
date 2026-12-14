package com.devsenior.vetturno.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public record CitaRequest(
        @NotNull(message = "Falta la fecha y la hora")
        @Future(message = "La cita debe ser futura") LocalDateTime fechaHora,
        @NotBlank(message = "El motivo es obligatorio") @Size(max = 255) String motivo,
        @NotNull(message = "Falta la mascota") @Positive Long mascotaId,
        @NotNull(message = "Falta el veterinario") @Positive Long veterinarioId) {
}
