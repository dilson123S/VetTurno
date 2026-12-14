package com.devsenior.vetturno.exception;

import java.time.LocalDateTime;
import java.util.Map;

public record ApiError(int status, String mensaje, Map<String, String> errores,
                       LocalDateTime timestamp) {
    public ApiError(int status, String mensaje) {
        this(status, mensaje, Map.of(), LocalDateTime.now());
    }
}
