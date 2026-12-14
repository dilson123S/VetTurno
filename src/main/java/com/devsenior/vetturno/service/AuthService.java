package com.devsenior.vetturno.service;

import com.devsenior.vetturno.dto.AuthResponse;
import com.devsenior.vetturno.dto.LoginRequest;
import com.devsenior.vetturno.dto.RegistroRequest;
import com.devsenior.vetturno.exception.ReglaNegocioException;
import com.devsenior.vetturno.model.Rol;
import com.devsenior.vetturno.model.Usuario;
import com.devsenior.vetturno.repository.UsuarioRepository;
import com.devsenior.vetturno.security.JwtService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

@Service
public class AuthService {
    private final UsuarioRepository usuarios;
    private final PasswordEncoder encoder;
    private final AuthenticationManager autenticador;
    private final JwtService jwt;

    public AuthService(UsuarioRepository usuarios, PasswordEncoder encoder,
                       AuthenticationManager autenticador, JwtService jwt) {
        this.usuarios = usuarios;
        this.encoder = encoder;
        this.autenticador = autenticador;
        this.jwt = jwt;
    }

    public AuthResponse registrar(RegistroRequest datos) {
        String email = datos.email().toLowerCase(Locale.ROOT);
        if (datos.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new ReglaNegocioException("La contraseña supera los 72 bytes que admite BCrypt");
        }
        String duplicado = "El correo ya está registrado";
        if (usuarios.existsByEmail(email)) {
            throw new ReglaNegocioException(duplicado);
        }
        Usuario usuario = new Usuario(email, encoder.encode(datos.password()), Rol.USER);
        try {
            usuarios.save(usuario);
        } catch (DataIntegrityViolationException ex) {
            if (usuarios.existsByEmail(email)) {
                throw new ReglaNegocioException(duplicado);
            }
            throw ex;
        }
        return new AuthResponse(jwt.generar(email, usuario.getRol().name()));
    }

    public AuthResponse login(LoginRequest datos) {
        String email = datos.email().toLowerCase(Locale.ROOT);
        var credenciales = UsernamePasswordAuthenticationToken.unauthenticated(email, datos.password());
        autenticador.authenticate(credenciales);
        Usuario usuario = usuarios.findByEmail(email).orElseThrow();
        return new AuthResponse(jwt.generar(email, usuario.getRol().name()));
    }
}
