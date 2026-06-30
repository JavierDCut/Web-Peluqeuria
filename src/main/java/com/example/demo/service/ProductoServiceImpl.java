package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.ProductoDTO;
import com.example.demo.model.Categoria;
import com.example.demo.model.Producto;
import com.example.demo.repository.CategoriaRepository;
import com.example.demo.repository.ProductoRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
     private final CategoriaRepository categoriaRepository;

   @Override
public void guardarProducto(ProductoDTO productoDTO) {

    Categoria categoria = categoriaRepository.findById(productoDTO.getCategoriaId())
            .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

    Producto producto = new Producto();

    producto.setNombre(productoDTO.getNombre());
    producto.setDescripcion(productoDTO.getDescripcion());
    producto.setPrecio(productoDTO.getPrecio());
    producto.setStock(productoDTO.getStock());
    producto.setImagen(productoDTO.getImagen());
    producto.setCategoria(categoria);

    productoRepository.save(producto);
}
    @Override
    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    @Override
    public List<Producto> obtenerPorCategoria(String categoria) {
       return productoRepository.findByCategoriaNombre(categoria);
    }



@Override
public Producto obtenerPorId(Long id) {
    return productoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
}

@Override
public void eliminarProducto(Long id) {
    productoRepository.deleteById(id);
}
@Override
public void actualizarProducto(Long id, ProductoDTO productoDTO) {

    Producto producto = productoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

    Categoria categoria = categoriaRepository.findById(productoDTO.getCategoriaId())
            .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

    producto.setNombre(productoDTO.getNombre());
    producto.setDescripcion(productoDTO.getDescripcion());
    producto.setPrecio(productoDTO.getPrecio());
    producto.setStock(productoDTO.getStock());
    producto.setImagen(productoDTO.getImagen());
    producto.setCategoria(categoria);

    productoRepository.save(producto);
}
}