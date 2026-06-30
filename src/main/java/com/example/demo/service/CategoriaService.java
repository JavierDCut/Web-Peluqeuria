package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Categoria;

public interface CategoriaService {

    List<Categoria> obtenerTodas();

    Categoria obtenerPorId(Long id);

    void guardar(Categoria categoria);

    void eliminar(Long id);
}