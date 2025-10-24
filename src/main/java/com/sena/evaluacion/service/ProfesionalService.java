package com.sena.evaluacion.service;


import org.springframework.stereotype.Service;

import com.sena.evaluacion.model.Profesional;
import com.sena.evaluacion.repository.ProfesionalRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProfesionalService {

    private final ProfesionalRepository profesionalRepository;

    public ProfesionalService(ProfesionalRepository profesionalRepository) {
        this.profesionalRepository = profesionalRepository;
    }

    public List<Profesional> listarProfesionales() {
        return profesionalRepository.findAll();
    }

    public Optional<Profesional> obtenerPorId(Integer id) {
        return profesionalRepository.findById(id);
    }

    public Profesional guardar(Profesional profesional) {
        return profesionalRepository.save(profesional);
    }

    public void eliminar(Integer id) {
        profesionalRepository.deleteById(id);
    }
}
