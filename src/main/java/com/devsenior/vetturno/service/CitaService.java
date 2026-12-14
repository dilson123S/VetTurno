package com.devsenior.vetturno.service;

import com.devsenior.vetturno.dto.CitaDTO;
import com.devsenior.vetturno.dto.CitaRequest;
import com.devsenior.vetturno.exception.ReglaNegocioException;
import com.devsenior.vetturno.model.Cita;
import com.devsenior.vetturno.model.Mascota;
import com.devsenior.vetturno.model.Veterinario;
import com.devsenior.vetturno.repository.CitaRepository;
import com.devsenior.vetturno.repository.MascotaRepository;
import com.devsenior.vetturno.repository.VeterinarioRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CitaService {
    private final CitaRepository citas;
    private final MascotaRepository mascotas;
    private final VeterinarioRepository veterinarios;

    public CitaService(CitaRepository citas, MascotaRepository mascotas,
                       VeterinarioRepository veterinarios) {
        this.citas = citas;
        this.mascotas = mascotas;
        this.veterinarios = veterinarios;
    }

    public CitaDTO crear(CitaRequest datos) {
        Mascota mascota = mascotas.findById(datos.mascotaId())
                .orElseThrow(() -> new ReglaNegocioException("La mascota no existe"));
        Veterinario veterinario = veterinarios.findById(datos.veterinarioId())
                .orElseThrow(() -> new ReglaNegocioException("El veterinario no existe"));

        LocalDateTime fecha = datos.fechaHora();
        if (!fecha.isAfter(LocalDateTime.now())) {
            throw new ReglaNegocioException("La cita debe ser futura");
        }

        String ocupado = "El veterinario ya tiene una cita en ese horario";
        if (citas.existsByVeterinarioIdAndFechaHora(veterinario.getId(), fecha)) {
            throw new ReglaNegocioException(ocupado);
        }

        Cita cita = new Cita(fecha, datos.motivo(), mascota, veterinario);
        try {
            return aDTO(citas.save(cita));
        } catch (DataIntegrityViolationException ex) {
            // Otra solicitud pudo reservar el turno después de la consulta.
            if (citas.existsByVeterinarioIdAndFechaHora(veterinario.getId(), fecha)) {
                throw new ReglaNegocioException(ocupado);
            }
            throw ex;
        }
    }

    public List<CitaDTO> listar() {
        return citas.findAllByOrderByFechaHoraAsc().stream().map(this::aDTO).toList();
    }

    public List<CitaDTO> porVeterinario(Long id) {
        return citas.findByVeterinarioIdOrderByFechaHoraAsc(id).stream().map(this::aDTO).toList();
    }

    private CitaDTO aDTO(Cita cita) {
        Mascota mascota = cita.getMascota();
        return new CitaDTO(cita.getId(), cita.getFechaHora(), cita.getMotivo(),
                mascota.getNombre(), mascota.getPropietario().getNombre(),
                cita.getVeterinario().getNombre());
    }
}
