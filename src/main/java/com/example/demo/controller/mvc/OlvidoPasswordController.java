package com.example.demo.controller.mvc;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import com.example.demo.service.EmailService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Controller
public class OlvidoPasswordController {

    private final UsuarioRepository usuarioRepository;
    private final EmailService emailService;
    private final BCryptPasswordEncoder passwordEncoder;

    public OlvidoPasswordController(UsuarioRepository usuarioRepository, EmailService emailService, BCryptPasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.emailService = emailService;
        this.passwordEncoder = passwordEncoder;
    }

    // 1. Muestra la pantalla para poner el email
    @GetMapping("/olvido-password")
    public String mostrarFormularioOlvido() {
        return "olvido-password"; // olvido-password.html
    }

    // 2. Procesa el email y envía el correo con el Token
    @PostMapping("/olvido-password")
    public String procesarOlvido(@RequestParam("email") String email, Model model) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(email);

        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            
            // Generamos un token único aleatorio (UUID)
            String token = UUID.randomUUID().toString();
            usuario.setResetPasswordToken(token);
            usuario.setTokenExpiration(LocalDateTime.now().plusMinutes(15)); // Caduca en 15 min
            usuarioRepository.save(usuario);

            // Creamos el enlace que irá dentro del email
            String enlace = "http://localhost:8080/restablecer-password?token=" + token;
            
            emailService.enviarCorreoRecuperacion(usuario.getEmail(), enlace);
        }

        // Por seguridad, mostramos el mismo mensaje de éxito aunque el email no exista 
        // (así los hackers no pueden adivinar qué correos están registrados).
        model.addAttribute("mensaje", "Si el correo existe, hemos enviado un enlace para restablecer tu contraseña.");
        return "olvido-password";
    }

    // 3. Muestra la pantalla para escribir la NUEVA contraseña (viene del enlace del email)
    @GetMapping("/restablecer-password")
    public String mostrarFormularioRestablecer(@RequestParam("token") String token, Model model) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByResetPasswordToken(token);

        if (usuarioOpt.isEmpty() || usuarioOpt.get().getTokenExpiration().isBefore(LocalDateTime.now())) {
            model.addAttribute("error", "El enlace es inválido o ha caducado.");
            return "olvido-password";
        }

        model.addAttribute("token", token);
        return "restablecer-password"; // restablecer-password.html
    }

    // 4. Guarda la nueva contraseña en MySQL
    @PostMapping("/restablecer-password")
    public String procesarRestablecer(@RequestParam("token") String token, 
                                      @RequestParam("password") String nuevaPassword, 
                                      Model model) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByResetPasswordToken(token);

        if (usuarioOpt.isEmpty() || usuarioOpt.get().getTokenExpiration().isBefore(LocalDateTime.now())) {
            model.addAttribute("error", "El token ha caducado.");
            return "olvido-password";
        }

        Usuario usuario = usuarioOpt.get();
        usuario.setPassword(passwordEncoder.encode(nuevaPassword)); // Encriptamos la nueva contraseña
        usuario.setResetPasswordToken(null); // Borramos el token para que no se pueda reutilizar
        usuario.setTokenExpiration(null);
        usuarioRepository.save(usuario);

        return "redirect:/login?cambioExito=true";
    }
}
