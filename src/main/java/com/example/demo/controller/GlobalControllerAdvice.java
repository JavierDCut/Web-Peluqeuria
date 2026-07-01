package com.example.demo.controller;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.Optional;

@ControllerAdvice // 🌟 Hace que esto se aplique a TODAS las vistas de la web
@AllArgsConstructor
public class GlobalControllerAdvice {

    private final UsuarioRepository usuarioRepository;

    @ModelAttribute("nombre") // 👈 Define la variable ${nombre} de forma global
    public String añadirNombreGlobal(Authentication authentication) {
        // Si el usuario está logueado, buscamos su nombre real en la base de datos
        if (authentication != null && authentication.isAuthenticated()) {
            Optional<Usuario> usuario = usuarioRepository.findByEmail(authentication.getName());
            if (usuario.isPresent()) {
                return usuario.get().getNombreCompleto(); // Retorna "Juan Pérez", "Carlos", etc.
            }
        }
        return ""; // Si es un visitante anónimo, devuelve vacío
    }
}