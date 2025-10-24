package com.sena.evaluacion.controller;

import com.sena.evaluacion.model.Cita;
import com.sena.evaluacion.model.Usuario;
import com.sena.evaluacion.service.CitaService;
import com.sena.evaluacion.service.ServicioService;
import com.sena.evaluacion.service.UsuarioService;
import com.sena.evaluacion.service.ProfesionalService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ViewController {

    private final CitaService citaService;
    private final ServicioService servicioService;
    private final ProfesionalService profesionalService;
    private final UsuarioService usuarioService;

    // Constructor con inyección de dependencias
    public ViewController(
            CitaService citaService,
            ServicioService servicioService,
            ProfesionalService profesionalService,
            UsuarioService usuarioService) {
        this.citaService = citaService;
        this.servicioService = servicioService;
        this.profesionalService = profesionalService;
        this.usuarioService = usuarioService;
    }

    // Redirigir raíz al login
    @GetMapping("/")
    public String redirigirALogin() {
        return "redirect:/login";
    }

    @GetMapping("/index")
    public String index(Model model, HttpSession session) {
        Usuario usuarioLogueado = (Usuario) session.getAttribute("usuarioLogueado");

        if (usuarioLogueado != null) {
            // Filtra las citas por el usuario logueado
            List<Cita> citasUsuario = citaService.listarCitas().stream()
                    .filter(c -> c.getUsuario() != null && c.getUsuario().getId().equals(usuarioLogueado.getId()))
                    .toList();

            model.addAttribute("usuario", usuarioLogueado);
            model.addAttribute("citasUsuario", citasUsuario);
        } else {
            model.addAttribute("mensaje", "Inicia sesión para ver tus citas.");
        }

        return "index";
    }

    // Página de profesionales
    @GetMapping("/profesionales")
    public String listarProfesionales(Model model, HttpSession session) {
        // Verifica si hay un usuario logueado
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }

        // Cargar los profesionales desde la base de datos
        model.addAttribute("profesionales", profesionalService.listarProfesionales());
        model.addAttribute("usuario", session.getAttribute("usuarioLogueado"));

        return "profesionales"; // Renderiza templates/profesionales.html
    }
}
