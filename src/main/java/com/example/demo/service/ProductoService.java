package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.ProductoDTO;
import com.example.demo.model.Producto;

public interface ProductoService {

    void guardarProducto(ProductoDTO productoDTO);

    List<Producto> obtenerTodos();

    List<Producto> obtenerPorCategoria(String categoria);

    Producto obtenerPorId(Long id);

    void actualizarProducto(Long id, ProductoDTO productoDTO);

    void eliminarProducto(Long id);
}
