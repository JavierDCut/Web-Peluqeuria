package com.example.demo.controller.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.dto.UsuarioDTO;
import com.example.demo.repository.ClienteRepository;
import com.example.demo.repository.PedidoRepository;
import com.example.demo.repository.ServicioTecnicoRepository;
import com.example.demo.repository.VentaRepository;
import com.example.demo.service.UsuarioService;

import lombok.AllArgsConstructor;

@Controller @AllArgsConstructor
public class AuthController {

    // Inyección de dependencias

    private final UsuarioService usuarioService;
    private final VentaRepository ventaRepository;
     private final ServicioTecnicoRepository servicioTecnicoRepository;
      private final ClienteRepository clienteRepository;
      private final PedidoRepository pedidoRepository;
  

    // Ruta que muestra el login de la página:

    @GetMapping("/")
    public String showHome() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    // Ruta que muestra y guarda un nuevo usuario

    @GetMapping("/register")
    public String mostrarRegistro(Model model) {
        model.addAttribute("usuario", new UsuarioDTO());
        return "register";
    }

    @PostMapping("/register")
    public String guardarUsuarioRegistrado(@ModelAttribute UsuarioDTO usuario) {
        usuarioService.registerNewUser(usuario);
        return "redirect:/login";

    }

    // Ruta para mostrar la página de bienvenida

   @GetMapping("/welcome")
public String dashboard(Model model){

    model.addAttribute("ventas", pedidoRepository.contarVentas());
    model.addAttribute("equiposReparacion", servicioTecnicoRepository.contarReparaciones());
    model.addAttribute("clientes", clienteRepository.count());
    model.addAttribute("stockTotal", ventaRepository.stockTotal());

    return "welcome";
}

}
