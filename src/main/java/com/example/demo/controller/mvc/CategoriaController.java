package com.example.demo.controller.mvc;

import com.example.demo.model.Categoria;
import com.example.demo.service.CategoriaService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@AllArgsConstructor
public class CategoriaController {

    private final CategoriaService categoriaService;

    @GetMapping("/admin/categorias")
    public String listarCategorias(Model model) {
        model.addAttribute("categorias", categoriaService.obtenerTodas());
        model.addAttribute("categoria", new Categoria());
        return "admin/categorias";
    }

    @PostMapping("/admin/categorias")
    public String guardarCategoria(@ModelAttribute Categoria categoria) {
        categoriaService.guardar(categoria);
        return "redirect:/admin/categorias";
    }

    @GetMapping("/admin/categorias/eliminar/{id}")
    public String eliminarCategoria(@PathVariable Long id) {
        categoriaService.eliminar(id);
        return "redirect:/admin/categorias";
    }
}
