package com.devsenior.vetturno.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank(message = "Falta el correo") @Email(message = "El correo no es válido") String email,
        @NotBlank(message = "Falta la contraseña") String password) {
}
