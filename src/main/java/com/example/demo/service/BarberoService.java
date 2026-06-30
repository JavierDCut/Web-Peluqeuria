package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Barbero;

public interface BarberoService {

    List<Barbero> obtenerTodos();

    List<Barbero> obtenerActivos();

    Barbero obtenerPorId(Long id);

}