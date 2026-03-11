package com.example.demo.controller.mvc;



import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.model.Factura;
import com.example.demo.model.Pedido;
import com.example.demo.repository.FacturaRepository;
import com.example.demo.service.PedidoService;

import lombok.AllArgsConstructor;

@Controller @AllArgsConstructor
public class GlobalPaginasController {
    private final PedidoService pedidoService;
    private final FacturaRepository facturaRepository;

      @GetMapping("/pedidos")
public String mostrarPedidos(){

    return "pedidos";
}
   @GetMapping("/ventas")
    public String mostrarVentas(){
        return "ventas";
    }
 
@GetMapping("/clientes")
public String clientes(){
    return "clientes";
}
@GetMapping("/servicioTecnico")
public String servicio(){
    return "servicioTecnico";
}
@GetMapping("/stock")
public String stock(){
    return "stock";
}
@GetMapping("/facturas")
public String facturas(){
    return "facturas";
}
@GetMapping("/empleados")
public String empleados(){
    return "empleados";
}
@GetMapping("/administracion")
public String administracion(){
    return "administracion";
}
@GetMapping("/nuevoPedido")
public String nuevoPedido(){
    return "nuevoPedido";
}
@PostMapping("/pedidos")
public String crearPedido(Pedido pedido){

    pedidoService.guardarPedido(pedido);

    return "redirect:/pedidos";
}
@GetMapping("/carrito")
public String carrito(){
    return "carrito";
}
@GetMapping("/productos")
public String productos(){
    return "productos";
}
@GetMapping("/nuevoCliente")
public String nuevoCliente(){
return "nuevoCliente";
}
@GetMapping("/factura/{id}")
public String verFactura(@PathVariable Long id, Model model){

    Factura factura = facturaRepository.findById(id).orElseThrow();

    model.addAttribute("factura", factura);

    return "factura";
}


@GetMapping("/nuevoServicio")
public String nuevoServicio(){
return "nuevoServicio";
}
}
