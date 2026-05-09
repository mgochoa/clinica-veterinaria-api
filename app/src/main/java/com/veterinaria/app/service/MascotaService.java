package com.veterinaria.app.service;


import com.veterinaria.app.dao.DuenoRepository;
import com.veterinaria.app.dao.MascotaRepository;
import com.veterinaria.app.model.Mascota;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class MascotaService {

    private final MascotaRepository mascotaRepository;
    private final DuenoRepository duenoRepository;

    public MascotaService(MascotaRepository mascotaRepository, DuenoRepository duenoRepository) {
        this.mascotaRepository = mascotaRepository;
        this.duenoRepository = duenoRepository;
    }

    public boolean guardar(Mascota mascota) {
        if (mascota == null || mascota.getNombre() == null || mascota.getNombre().trim().isEmpty()) {
            return false;
        }

        if (mascota.getEdad() < 0) {
            return false;
        }

        if (mascota.getIdDueno() == null || mascota.getIdDueno() <= 0) {
            return false;
        }

        if (!duenoRepository.existsById(mascota.getIdDueno())) {
            return false;
        }

        mascotaRepository.save(mascota);
        return true;
    }

    public List<Mascota> buscarTodos() {
        return mascotaRepository.findAll();
    }

    public Mascota buscarPorId(int id) {
        if (id <= 0) {
            return null;
        }
        return mascotaRepository.findById((long) id).orElse(null);
    }

    public List<Mascota> buscarPorDueno(int idDueno) {
        if (idDueno <= 0) {
            return List.of();
        }
        return mascotaRepository.findByDuenoId((long) idDueno);
    }

    public boolean actualizar(int id, Mascota mascota) {
        if (id <= 0 || mascota == null || mascota.getNombre() == null || mascota.getNombre().trim().isEmpty()) {
            return false;
        }

        if (mascota.getEdad() < 0) {
            return false;
        }

        if (mascota.getIdDueno() == null || mascota.getIdDueno() <= 0) {
            return false;
        }

        if (!mascotaRepository.existsById((long) id)) {
            return false;
        }

        if (!duenoRepository.existsById(mascota.getIdDueno())) {
            return false;
        }

        mascota.setId((long) id);
        mascotaRepository.save(mascota);
        return true;
    }

    public boolean eliminar(int id) {
        if (id <= 0) {
            return false;
        }

        if (!mascotaRepository.existsById((long) id)) {
            return false;
        }

        mascotaRepository.deleteById((long) id);
        return true;
    }
}