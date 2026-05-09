package com.veterinaria.app.service;


import com.veterinaria.app.dao.CitaRepository;
import com.veterinaria.app.dao.MascotaRepository;
import com.veterinaria.app.model.Cita;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CitaService {

    private final CitaRepository citaRepository;
    private final MascotaRepository mascotaRepository;

    public CitaService(CitaRepository citaRepository, MascotaRepository mascotaRepository) {
        this.citaRepository = citaRepository;
        this.mascotaRepository = mascotaRepository;
    }

    public boolean guardar(Cita cita) {
        if (cita == null || cita.getFechaHora() == null || cita.getFechaHora().isBefore(LocalDateTime.now())) {
            return false;
        }

        if (cita.getMascotaId() == null || cita.getMascotaId() <= 0) {
            return false;
        }

        if (!mascotaRepository.existsById(cita.getMascotaId())) {
            return false;
        }

        citaRepository.save(cita);
        return true;
    }

    public List<Cita> buscarTodos() {
        return citaRepository.findAll();
    }

    public Cita buscarPorId(int id) {
        if (id <= 0) {
            return null;
        }
        return citaRepository.findById((long) id).orElse(null);
    }

    public boolean actualizar(int id, Cita cita) {
        if (id <= 0 || cita == null || cita.getFechaHora() == null || cita.getFechaHora().isBefore(LocalDateTime.now())) {
            return false;
        }

        if (cita.getMascotaId() == null || cita.getMascotaId() <= 0) {
            return false;
        }

        if (!citaRepository.existsById((long) id)) {
            return false;
        }

        if (!mascotaRepository.existsById(cita.getMascotaId())) {
            return false;
        }

        cita.setId((long) id);
        citaRepository.save(cita);
        return true;
    }

    public boolean eliminar(int id) {
        if (id <= 0) {
            return false;
        }

        if (!citaRepository.existsById((long) id)) {
            return false;
        }

        citaRepository.deleteById((long) id);
        return true;
    }
}