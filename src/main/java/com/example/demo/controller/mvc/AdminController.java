package com.example.demo.controller.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.service.CategoriaService;
import com.example.demo.service.PedidoService;
import com.example.demo.service.ProductoService;
import com.example.demo.service.UsuarioService;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class AdminController {

    private final ProductoService productoService;
    private final CategoriaService categoriaService;
    private final PedidoService pedidoService;
    private final UsuarioService usuarioService;

    @GetMapping("/admin")
    public String dashboard(Model model){

        model.addAttribute("productos",
                productoService.obtenerTodos().size());

        model.addAttribute("categorias",
                categoriaService.obtenerTodas().size());

        model.addAttribute("pedidos",
                pedidoService.obtenerTodos().size());

        model.addAttribute("usuarios",
                usuarioService.obtenerTodos().size());

        model.addAttribute("ventasHoy", pedidoService.ventasHoy());
model.addAttribute("ventasMes", pedidoService.ventasMes());
model.addAttribute("pedidosPendientes", pedidoService.pedidosPendientes());
        

        return "admin/dashboard";
    }

}