package com.sena.evaluacion.controller;

import com.sena.evaluacion.model.Usuario;
import com.sena.evaluacion.service.UsuarioService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Mostrar formulario de registro
    @GetMapping("/registro")
    public String registro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro";
    }

    @PostMapping("/registro/guardar")
    public String guardarRegistro(@ModelAttribute Usuario usuario) {
        usuarioService.guardar(usuario);
        return "redirect:/login";
    }


    // Mostrar formulario de login
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login/verificar")
    public String verificarLogin(@RequestParam String email,
                                 @RequestParam String password,
                                 Model model,
                                 HttpSession session) {
        Optional<Usuario> usuarioOpt = usuarioService.listarUsuarios().stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email) && u.getPassword().equals(password))
                .findFirst();

        if (usuarioOpt.isPresent()) {
            // Guardar usuario en sesión
            session.setAttribute("usuarioLogueado", usuarioOpt.get());
            return "redirect:/index"; // redirige al panel
        } else {
            model.addAttribute("error", "Correo o contraseña incorrectos");
            return "login";
        }
    }
    @GetMapping("/logout")
    public String cerrarSesion(HttpSession session) {
        session.invalidate(); // Elimina todos los datos de la sesión
        return "redirect:/login";
    }


}
