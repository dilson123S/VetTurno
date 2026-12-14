package com.devsenior.vetturno.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PropietarioRequest(
        @NotBlank(message = "El nombre es obligatorio") @Size(max = 100) String nombre,
        @NotBlank(message = "El teléfono es obligatorio") @Size(max = 30) String telefono,
        @Email(message = "El correo no es válido") @Size(max = 150) String email) {
}
