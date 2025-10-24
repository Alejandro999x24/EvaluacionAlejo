package com.sena.evaluacion.controller;

import com.sena.evaluacion.model.Cita;
import com.sena.evaluacion.model.Usuario;
import com.sena.evaluacion.service.CitaService;
import com.sena.evaluacion.service.UsuarioService;
import com.sena.evaluacion.service.ServicioService;
import com.sena.evaluacion.service.ProfesionalService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CitaViewController {

    private final CitaService citaService;
    private final UsuarioService usuarioService;
    private final ServicioService servicioService;
    private final ProfesionalService profesionalService;

    public CitaViewController(
            CitaService citaService,
            UsuarioService usuarioService,
            ServicioService servicioService,
            ProfesionalService profesionalService) {
        this.citaService = citaService;
        this.usuarioService = usuarioService;
        this.servicioService = servicioService;
        this.profesionalService = profesionalService;
    }

    @GetMapping("/citas")
    public String listarCitas(Model model, HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }

        model.addAttribute("citas", citaService.listarCitas());
        model.addAttribute("usuarios", usuarioService.listarUsuarios());
        model.addAttribute("servicios", servicioService.listarServicios());
        model.addAttribute("profesionales", profesionalService.listarProfesionales());
        model.addAttribute("cita", new Cita());
        return "citas";
    }

    @PostMapping("/citas/guardar")
    public String guardarCita(@ModelAttribute Cita cita, HttpSession session) {
        Usuario usuarioLogueado = (Usuario) session.getAttribute("usuarioLogueado");
        if (usuarioLogueado != null) {
            cita.setUsuario(usuarioLogueado);
        }
        citaService.guardar(cita);
        return "redirect:/citas";
    }
}
