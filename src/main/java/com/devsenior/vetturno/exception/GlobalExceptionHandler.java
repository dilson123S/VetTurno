package com.devsenior.vetturno.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.util.TreeMap;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> validacion(MethodArgumentNotValidException ex) {
        var errores = new TreeMap<String, String>();
        for (var error : ex.getBindingResult().getFieldErrors()) {
            errores.putIfAbsent(error.getField(), error.getDefaultMessage());
        }
        return ResponseEntity.badRequest().body(
                new ApiError(400, "Datos inválidos", errores, LocalDateTime.now()));
    }

    @ExceptionHandler(ReglaNegocioException.class)
    public ResponseEntity<ApiError> negocio(ReglaNegocioException ex) {
        return ResponseEntity.badRequest().body(new ApiError(400, ex.getMessage()));
    }

    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class})
    public ResponseEntity<ApiError> formato() {
        return ResponseEntity.badRequest().body(new ApiError(400, "Revisa el formato de los datos"));
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiError> credenciales() {
        return ResponseEntity.status(401).body(new ApiError(401, "Correo o contraseña incorrectos"));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> inesperado() {
        return ResponseEntity.internalServerError().body(new ApiError(500, "Error interno del servidor"));
    }
}
