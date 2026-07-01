package com.example.demo.controller.mvc;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/perfil")
public class PerfilController {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder; // Para encriptar la nueva clave

    public PerfilController(UsuarioRepository usuarioRepository, BCryptPasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // 1. Mostrar la pantalla de perfil con los datos actuales
    @GetMapping
    public String verPerfil(Model model, Authentication authentication) {
        if (authentication == null) return "redirect:/login";

        Usuario usuario = usuarioRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        model.addAttribute("usuario", usuario);
        return "perfil"; // Redirige a perfil.html
    }

    // 2. Procesar la actualización del perfil
   @PostMapping("/actualizar")
public String actualizarPerfil(@ModelAttribute("usuario") Usuario datosActualizados, 
                               @RequestParam(value = "oldPassword", required = false) String oldPassword,
                               @RequestParam(value = "nuevaPassword", required = false) String nuevaPassword,
                               Authentication authentication,
                               Model model) {
    if (authentication == null) return "redirect:/login";

    Usuario usuarioBD = usuarioRepository.findByEmail(authentication.getName())
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

    // 1. Si el usuario intenta cambiar la contraseña (escribió algo en el campo de la nueva)
    if (nuevaPassword != null && !nuevaPassword.trim().isEmpty()) {
        
        // Verificamos si introdujo la contraseña vieja y si coincide con la de la BD
        if (oldPassword == null || oldPassword.isEmpty() || !passwordEncoder.matches(oldPassword, usuarioBD.getPassword())) {
            // Si no coincide, devolvemos a la pantalla con un mensaje de error
            model.addAttribute("usuario", usuarioBD);
            model.addAttribute("errorPassword", "La contraseña actual no es correcta.");
            return "perfil"; 
        }
        
        // Si la vieja es correcta, encriptamos y guardamos la nueva
        String passwordEncriptada = passwordEncoder.encode(nuevaPassword);
        usuarioBD.setPassword(passwordEncriptada);
    }

    // 2. Actualizamos el resto de datos básicos
    usuarioBD.setNombreCompleto(datosActualizados.getNombreCompleto());
    
    String emailAnterior = usuarioBD.getEmail();
    usuarioBD.setEmail(datosActualizados.getEmail());
    usuarioRepository.save(usuarioBD);

    // Si cambió el correo, lo deslogueamos para que entre con el nuevo
    if (!usuarioBD.getEmail().equals(emailAnterior)) {
        return "redirect:/logout";
    }

    return "redirect:/perfil?exito=true";
}
}
