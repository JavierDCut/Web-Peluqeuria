package com.example.demo.controller.mvc;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.dto.UsuarioDTO;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import com.example.demo.service.UsuarioService;

import lombok.AllArgsConstructor;

@Controller @AllArgsConstructor
public class AuthController {

    // Inyección de dependencias

    private final UsuarioService usuarioService;
private final UsuarioRepository usuarioRepository;
  

    // Ruta que muestra el login de la página:


    @GetMapping("/home")
    public String mostrarLogin() {
        
        return "home";
    }
    @ModelAttribute("nombre")
public String nombreUsuario(Authentication authentication) {

    if (authentication == null || !authentication.isAuthenticated()
            || authentication.getName().equals("anonymousUser")) {
        return "";
    }

    Usuario usuario = usuarioRepository
            .findByEmail(authentication.getName())
            .orElse(null);

    if (usuario == null) {
        return "";
    }

    return usuario.getNombreCompleto();
}
      @GetMapping("/iniciarSesion")
    public String iniciarSesion() {
        return "iniciarSesion";
    }


    // Ruta que muestra y guarda un nuevo usuario

    @GetMapping("/register")
    public String mostrarRegistro(Model model) {
        model.addAttribute("usuario", new UsuarioDTO());
        return "register";
    }

    @PostMapping("/register")
    public String guardarUsuarioRegistrado(@ModelAttribute UsuarioDTO usuario) {
        usuarioService.registrarNuevoUsuario(usuario);
        return "redirect:/iniciarSesion";

    }

    // Ruta para mostrar la página de bienvenida

  







}
