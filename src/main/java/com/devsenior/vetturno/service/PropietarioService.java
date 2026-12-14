package com.devsenior.vetturno.service;

import com.devsenior.vetturno.dto.PropietarioDTO;
import com.devsenior.vetturno.dto.PropietarioRequest;
import com.devsenior.vetturno.model.Propietario;
import com.devsenior.vetturno.repository.PropietarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropietarioService {
    private final PropietarioRepository propietarios;

    public PropietarioService(PropietarioRepository propietarios) {
        this.propietarios = propietarios;
    }

    public PropietarioDTO crear(PropietarioRequest datos) {
        Propietario propietario = new Propietario(datos.nombre(), datos.telefono(), datos.email());
        return aDTO(propietarios.save(propietario));
    }

    public List<PropietarioDTO> listar() {
        return propietarios.findAll().stream().map(this::aDTO).toList();
    }

    private PropietarioDTO aDTO(Propietario propietario) {
        return new PropietarioDTO(propietario.getId(), propietario.getNombre(),
                propietario.getTelefono(), propietario.getEmail());
    }
}
