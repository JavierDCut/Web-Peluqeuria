package com.example.demo.controller.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.EstadoPedido;
import com.example.demo.model.Pedido;
import com.example.demo.service.DetallePedidoService;
import com.example.demo.service.PedidoService;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class AdminPedidoController {

    private final PedidoService pedidoService;
    private final DetallePedidoService detallePedidoService;

    @GetMapping("/admin/pedidos")
    public String pedidos(Model model){

        model.addAttribute("pedidos", pedidoService.obtenerTodos());

        return "admin/pedidos";

    }
@GetMapping("/admin/pedidos/{id}")
public String detallePedido(@PathVariable Long id, Model model) {

    Pedido pedido = pedidoService.obtenerPorId(id);

    model.addAttribute("pedido", pedido);
    model.addAttribute("detalles", detallePedidoService.obtenerPorPedido(pedido));

model.addAttribute("estados",
        pedidoService.obtenerEstadosDisponibles(pedido));

    return "admin/detallePedido";

}
@PostMapping("/admin/pedidos/cambiarEstado")
public String cambiarEstado(@RequestParam Long pedidoId,
                            @RequestParam EstadoPedido estado){

  

    pedidoService.cambiarEstado(pedidoId, estado);

    return "redirect:/admin/pedidos";

}
}
