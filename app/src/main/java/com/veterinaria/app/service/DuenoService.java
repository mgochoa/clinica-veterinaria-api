package com.veterinaria.app.service;


import com.veterinaria.app.dao.DuenoRepository;
import com.veterinaria.app.model.Dueno;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DuenoService {

    private final DuenoRepository duenoRepository;

    public DuenoService(DuenoRepository duenoRepository) {
        this.duenoRepository = duenoRepository;
    }

    public boolean guardar(Dueno dueno) {

        // Validación
        if (dueno.getNombre() == null || dueno.getNombre().isEmpty()) {
            return false;
        }

        if (dueno.getTelefono() == null || dueno.getTelefono().length() < 7) {
            return false;
        }

        if (dueno.getEmail() == null || !dueno.getEmail().contains("@")) {
            return false;
        }

        duenoRepository.save(dueno);
        return true;
    }

    public List<Dueno> buscarTodos() {
        return duenoRepository.findAll();
    }

    public Dueno buscarPorId(int id) {
        if (id <= 0) {
            return null;
        }
        return duenoRepository.findById((long) id).orElse(null);
    }

    public boolean actualizar(int id, Dueno dueno) {
        if (id <= 0 || dueno == null) {
            return false;
        }

        if (!duenoRepository.existsById((long) id)) {
            return false;
        }

        dueno.setId((long) id);
        duenoRepository.save(dueno);
        return true;
    }

    public boolean eliminar(int id) {
        if (id <= 0 || !duenoRepository.existsById((long) id)) {
            return false;
        }

        duenoRepository.deleteById((long) id);
        return true;
    }
}