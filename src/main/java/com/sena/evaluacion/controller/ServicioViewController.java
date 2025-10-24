package com.sena.evaluacion.controller;

import com.sena.evaluacion.service.ServicioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/servicios")
public class ServicioViewController {

    private final ServicioService servicioService;

    public ServicioViewController(ServicioService servicioService) {
        this.servicioService = servicioService;
    }

    // Solo listar servicios, sin agregar ni eliminar
    @GetMapping
    public String listarServicios(Model model) {
        model.addAttribute("servicios", servicioService.listarServicios());
        return "servicios";
    }
}
