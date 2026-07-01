package com.example.demo.controller.mvc;

import com.example.demo.model.Resena;
import com.example.demo.model.Usuario;
import com.example.demo.repository.ResenaRepository;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/opiniones")
public class ResenaController {

    private final ResenaRepository resenaRepository;
    private final UsuarioRepository usuarioRepository;

    // Inyección por constructor limpia
    public ResenaController(ResenaRepository resenaRepository, UsuarioRepository usuarioRepository) {
        this.resenaRepository = resenaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // 1. Mostrar la página de opiniones
    @GetMapping
    public String verOpiniones(Model model) {
        model.addAttribute("listaOpiniones", resenaRepository.findAll());
        model.addAttribute("nuevaResena", new Resena());
        return "opiniones"; // Redirige a opiniones.html en templates
    }

    // 2. Guardar la opinión del cliente registrado
    @PostMapping("/guardar")
    public String guardarOpinioN(@ModelAttribute("nuevaResena") Resena resena, 
                                 Authentication authentication) {
        
        // Si no está logueado, lo mandamos a iniciar sesión
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        // Buscamos el usuario logueado en la BD por su email
        Usuario usuario = usuarioRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Rellenamos los datos automáticos de la reseña
        resena.setUsuario(usuario);
        resena.setFecha(LocalDate.now());

        resenaRepository.save(resena);

        return "redirect:/opiniones?exito=true";
    }
}
