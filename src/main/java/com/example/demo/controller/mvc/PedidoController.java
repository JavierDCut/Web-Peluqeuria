package com.example.demo.controller.mvc;

import com.example.demo.model.Pedido;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import com.example.demo.service.DetallePedidoService;
import com.example.demo.service.FacturaPdfService;
import com.example.demo.service.PedidoService;
import lombok.AllArgsConstructor;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@AllArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;
    private final UsuarioRepository usuarioRepository;
    private final DetallePedidoService detallePedidoService;
    private final FacturaPdfService facturaPdfService;


    @GetMapping("/mis-pedidos")
    public String misPedidos(Authentication authentication, Model model) {

        Usuario usuario = usuarioRepository.findByEmail(authentication.getName())
                .orElseThrow();

        model.addAttribute("pedidos", pedidoService.obtenerPedidosFinalizadosUsuario(usuario));

        return "misPedidos";
    }
    @GetMapping("/mis-pedidos/{id}")
public String detallePedido(@PathVariable Long id,
                            Authentication authentication,
                            Model model) {

    Usuario usuario = usuarioRepository.findByEmail(authentication.getName())
            .orElseThrow();

    Pedido pedido = pedidoService.obtenerPorId(id);

    // Seguridad: impedir ver pedidos de otros usuarios
    if (!pedido.getUsuario().getId().equals(usuario.getId())) {
        return "redirect:/mis-pedidos";
    }

    model.addAttribute("pedido", pedido);
    model.addAttribute("detalles",
            detallePedidoService.obtenerPorPedido(pedido));

    return "detallePedido";
}
@GetMapping("/mis-pedidos/{id}/factura")
public ResponseEntity<byte[]> descargarFactura(@PathVariable Long id,
                                               Authentication authentication) {

    Usuario usuario = usuarioRepository.findByEmail(authentication.getName())
            .orElseThrow();

    Pedido pedido = pedidoService.obtenerPorId(id);

    if (!pedido.getUsuario().getId().equals(usuario.getId())) {
        return ResponseEntity.status(403).build();
    }

    byte[] pdf = facturaPdfService.generarFactura(
            pedido,
            detallePedidoService.obtenerPorPedido(pedido)
    );

    return ResponseEntity.ok()
            .header("Content-Disposition", "attachment; filename=factura-" + pedido.getId() + ".pdf")
            .contentType(MediaType.APPLICATION_PDF)
            .body(pdf);
}
}