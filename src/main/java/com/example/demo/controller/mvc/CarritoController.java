package com.example.demo.controller.mvc;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.dto.CheckoutDTO;
import com.example.demo.model.DetallePedido;
import com.example.demo.model.FormaPago;
import com.example.demo.model.Pedido;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import com.example.demo.service.DetallePedidoService;
import com.example.demo.service.EmailService;
import com.example.demo.service.PedidoService;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class CarritoController {

    private final PedidoService pedidoService;
    private final DetallePedidoService detallePedidoService;
    private final UsuarioRepository usuarioRepository;
    private final EmailService emailService;

    @GetMapping("/carrito")
    public String verCarrito(Authentication authentication, Model model) {

        Usuario usuario = usuarioRepository
                .findByEmail(authentication.getName())
                .orElseThrow();

        Pedido pedido = pedidoService.obtenerPedidoBorrador(usuario);

        model.addAttribute("detalles",
                detallePedidoService.obtenerDetalles(pedido));

        model.addAttribute("total",
                detallePedidoService.calcularTotal(pedido));

        return "carrito";
    }

    @GetMapping("/carrito/agregar/{id}")
    public String agregarProducto(@PathVariable Long id,
                                  Authentication authentication) {

        Usuario usuario = usuarioRepository
                .findByEmail(authentication.getName())
                .orElseThrow();

        Pedido pedido = pedidoService.obtenerPedidoBorrador(usuario);

        detallePedidoService.agregarProducto(pedido, id);

        return "redirect:/carrito";
    }

    @GetMapping("/carrito/eliminar/{id}")
    public String eliminarProducto(@PathVariable Long id) {

        detallePedidoService.eliminarProducto(id);

        return "redirect:/carrito";
    }

@GetMapping("/carrito/sumar/{id}")
public String sumar(@PathVariable Long id,
                    RedirectAttributes redirectAttributes) {

    DetallePedido detalle = detallePedidoService.obtenerPorId(id);

    if (detalle.getCantidad() >= detalle.getProducto().getStock()) {

        redirectAttributes.addFlashAttribute(
                "error",
                "❌ No hay más unidades disponibles de " + detalle.getProducto().getNombre());

        return "redirect:/carrito";
    }

    detallePedidoService.aumentarCantidad(id);

    return "redirect:/carrito";
}
@GetMapping("/carrito/restar/{id}")
public String restar(@PathVariable Long id){

    detallePedidoService.disminuirCantidad(id);

    return "redirect:/carrito";
}
@GetMapping("/checkout")
public String checkout(Authentication authentication, Model model) {

    Usuario usuario = usuarioRepository
            .findByEmail(authentication.getName())
            .orElseThrow();

    Pedido pedido = pedidoService.obtenerPedidoBorrador(usuario);

    model.addAttribute("checkout", new CheckoutDTO());
    model.addAttribute("formasPago", FormaPago.values());

    model.addAttribute("detalles", detallePedidoService.obtenerDetalles(pedido));
    model.addAttribute("total", detallePedidoService.calcularTotal(pedido));

    return "checkout";
}
@PostMapping("/checkout")
public String confirmarCompra(@ModelAttribute CheckoutDTO checkoutDTO,
                              Authentication authentication) {

    Usuario usuario = usuarioRepository
            .findByEmail(authentication.getName())
            .orElseThrow();

    Pedido pedido = pedidoService.obtenerPedidoBorrador(usuario);

    pedidoService.finalizarCompra(pedido, checkoutDTO);
    /*emailService.enviarCorreoPedido(pedido);*/

    if (checkoutDTO.getFormaPago() == FormaPago.BIZUM) {
        return "redirect:/bizum-instrucciones/" + pedido.getId();
    }

    return "redirect:/mis-pedidos";
}
@GetMapping("/bizum-instrucciones/{id}")
public String bizumInstrucciones(@PathVariable Long id, Model model) {

    Pedido pedido = pedidoService.obtenerPorId(id);

    model.addAttribute("pedido", pedido);

    return "bizumInstrucciones";
}
}
