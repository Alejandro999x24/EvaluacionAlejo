package com.sena.evaluacion.controller;

import com.sena.evaluacion.model.Profesional;
import com.sena.evaluacion.service.ProfesionalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/profesionales")
@CrossOrigin(origins = "*")
public class ProfesionalController {

    private final ProfesionalService profesionalService;

    public ProfesionalController(ProfesionalService profesionalService) {
        this.profesionalService = profesionalService;
    }

    @GetMapping
    public List<Profesional> listar() {
        return profesionalService.listarProfesionales();
    }

    @GetMapping("/{id}")
    public Optional<Profesional> obtenerPorId(@PathVariable Integer id) {
        return profesionalService.obtenerPorId(id);
    }

    @PostMapping
    public Profesional crear(@RequestBody Profesional profesional) {
        return profesionalService.guardar(profesional);
    }

    @PutMapping("/{id}")
    public Profesional actualizar(@PathVariable Integer id, @RequestBody Profesional profesional) {
        profesional.setId(id);
        return profesionalService.guardar(profesional);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        profesionalService.eliminar(id);
    }
}
