package com.sena.evaluacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sena.evaluacion.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}
