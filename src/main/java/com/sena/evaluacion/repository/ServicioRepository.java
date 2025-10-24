package com.sena.evaluacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sena.evaluacion.model.Servicio;

public interface ServicioRepository extends JpaRepository<Servicio, Integer> {
}
