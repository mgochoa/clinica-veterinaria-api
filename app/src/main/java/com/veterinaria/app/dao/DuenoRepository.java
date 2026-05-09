package com.veterinaria.app.dao;

import com.veterinaria.app.model.Dueno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DuenoRepository extends JpaRepository<Dueno, Long> {
}
