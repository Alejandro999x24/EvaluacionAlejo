package com.sena.evaluacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sena.evaluacion.model.Cita;

public interface CitaRepository extends JpaRepository<Cita, Integer> {
}
