package com.devsenior.vetturno.service;

import com.devsenior.vetturno.dto.VeterinarioDTO;
import com.devsenior.vetturno.dto.VeterinarioRequest;
import com.devsenior.vetturno.model.Veterinario;
import com.devsenior.vetturno.repository.VeterinarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeterinarioService {
    private final VeterinarioRepository veterinarios;

    public VeterinarioService(VeterinarioRepository veterinarios) {
        this.veterinarios = veterinarios;
    }

    public VeterinarioDTO crear(VeterinarioRequest datos) {
        Veterinario veterinario = new Veterinario(datos.nombre(), datos.especialidad());
        return aDTO(veterinarios.save(veterinario));
    }

    public List<VeterinarioDTO> listar() {
        return veterinarios.findAll().stream().map(this::aDTO).toList();
    }

    private VeterinarioDTO aDTO(Veterinario veterinario) {
        return new VeterinarioDTO(veterinario.getId(), veterinario.getNombre(), veterinario.getEspecialidad());
    }
}
