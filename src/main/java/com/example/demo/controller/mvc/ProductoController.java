package com.example.demo.controller.mvc;

import com.example.demo.dto.ProductoDTO;
import com.example.demo.model.Producto;
import com.example.demo.repository.CategoriaRepository;
import com.example.demo.service.ProductoService;

import lombok.AllArgsConstructor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@AllArgsConstructor
public class ProductoController {

    private final ProductoService productoService;
    private final CategoriaRepository categoriaRepository;

    // Definimos dónde se guardarán las imágenes dentro de tu proyecto
// Se guardará en una carpeta "uploads" fuera del código, en la raíz del proyecto
private final String RUTA_IMAGENES = Paths.get("uploads").toAbsolutePath().toString();

    @GetMapping("/admin/productos")
    public String listarProductos(Model model) {
        model.addAttribute("productos", productoService.obtenerTodos());
        return "admin/productos";
    }

    @GetMapping("/admin/productos/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("producto", new ProductoDTO());
        model.addAttribute("categorias", categoriaRepository.findAll());
        return "admin/nuevoProducto";
    }

   @PostMapping("/admin/productos")
public String guardarProducto(@ModelAttribute("producto") ProductoDTO productoDTO, 
                              @RequestParam("imagenFile") MultipartFile imagenFile) {
    
    if (!imagenFile.isEmpty()) {
        try {
            Path directorioPath = Paths.get(RUTA_IMAGENES);
            if (!Files.exists(directorioPath)) {
                Files.createDirectories(directorioPath);
            }

            String nombreOriginal = imagenFile.getOriginalFilename().replaceAll("\\s+", "_");
            String nombreUnico = UUID.randomUUID().toString() + "_" + nombreOriginal;
            
            // Guardamos físicamente en la carpeta externa 'uploads'
            Path rutaCompleta = directorioPath.resolve(nombreUnico);
            Files.write(rutaCompleta, imagenFile.getBytes());

            productoDTO.setImagen(nombreUnico);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    productoService.guardarProducto(productoDTO);
    return "redirect:/admin/productos";
}
    @GetMapping("/admin/productos/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {

        Producto producto = productoService.obtenerPorId(id);

        ProductoDTO productoDTO = new ProductoDTO();
        productoDTO.setNombre(producto.getNombre());
        productoDTO.setDescripcion(producto.getDescripcion());
        productoDTO.setPrecio(producto.getPrecio());
        productoDTO.setStock(producto.getStock());
        productoDTO.setImagen(producto.getImagen());
        productoDTO.setCategoriaId(producto.getCategoria().getId());

        model.addAttribute("producto", productoDTO);
        model.addAttribute("id", id);
        model.addAttribute("categorias", categoriaRepository.findAll());

        return "admin/editarProducto";
    }

    @PostMapping("/admin/productos/editar/{id}")
    public String actualizarProducto(@PathVariable Long id,
                                     @ModelAttribute ProductoDTO productoDTO) {

        productoService.actualizarProducto(id, productoDTO);

        return "redirect:/admin/productos";
    }

    @GetMapping("/admin/productos/eliminar/{id}")
    public String eliminarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
        return "redirect:/admin/productos";
    }

    @GetMapping("/ropa")
    public String ropa(Model model) {
        model.addAttribute("productos", productoService.obtenerPorCategoria("ropa"));
        return "ropa";
    }

    @GetMapping("/accesorios")
    public String accesorios(Model model) {
        model.addAttribute("productos", productoService.obtenerPorCategoria("accesorios"));
        return "accesorios";
    }

    @GetMapping("/promociones")
    public String promociones(Model model) {
        model.addAttribute("productos", productoService.obtenerPorCategoria("promociones"));
        return "promociones";
    }

    @GetMapping("/ofertas")
    public String ofertas(Model model) {
        model.addAttribute("productos", productoService.obtenerPorCategoria("ofertas"));
        return "ofertas";
    }
}