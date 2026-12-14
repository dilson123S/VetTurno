package com.devsenior.vetturno.service;

import com.devsenior.vetturno.dto.MascotaDTO;
import com.devsenior.vetturno.dto.MascotaRequest;
import com.devsenior.vetturno.exception.ReglaNegocioException;
import com.devsenior.vetturno.model.Mascota;
import com.devsenior.vetturno.model.Propietario;
import com.devsenior.vetturno.repository.MascotaRepository;
import com.devsenior.vetturno.repository.PropietarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MascotaService {
    private final MascotaRepository mascotas;
    private final PropietarioRepository propietarios;

    public MascotaService(MascotaRepository mascotas, PropietarioRepository propietarios) {
        this.mascotas = mascotas;
        this.propietarios = propietarios;
    }

    public MascotaDTO crear(MascotaRequest datos) {
        Propietario propietario = propietarios.findById(datos.propietarioId())
                .orElseThrow(() -> new ReglaNegocioException("El propietario no existe"));
        Mascota mascota = new Mascota(datos.nombre(), datos.especie(), datos.raza(), propietario);
        return aDTO(mascotas.save(mascota));
    }

    public List<MascotaDTO> listar() {
        return mascotas.findAll().stream().map(this::aDTO).toList();
    }

    private MascotaDTO aDTO(Mascota mascota) {
        return new MascotaDTO(mascota.getId(), mascota.getNombre(),
                mascota.getEspecie(), mascota.getRaza(),
                mascota.getPropietario().getId(), mascota.getPropietario().getNombre());
    }
}
