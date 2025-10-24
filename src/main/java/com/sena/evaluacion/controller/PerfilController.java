package com.sena.evaluacion.controller;

import com.sena.evaluacion.model.Usuario;
import com.sena.evaluacion.model.Cita;
import com.sena.evaluacion.service.CitaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class PerfilController {

    private final CitaService citaService;

    public PerfilController(CitaService citaService) {
        this.citaService = citaService;
    }

    @GetMapping("/perfil")
    public String mostrarPerfil(Model model, HttpSession session) {
        // Verificar si el usuario ha iniciado sesión
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
        if (usuario == null) {
            return "redirect:/login";
        }

        // Agregar datos del usuario
        model.addAttribute("usuario", usuario);

        // Filtrar las citas que pertenecen a este usuario
        List<Cita> citasUsuario = citaService.listarCitas().stream()
                .filter(c -> c.getUsuario() != null && c.getUsuario().getId().equals(usuario.getId()))
                .toList();

        model.addAttribute("citas", citasUsuario);

        return "perfil";
    }
}
