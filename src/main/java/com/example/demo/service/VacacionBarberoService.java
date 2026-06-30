package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import com.example.demo.model.Barbero;
import com.example.demo.model.VacacionBarbero;

public interface VacacionBarberoService {

    boolean estaDeVacaciones(
            Barbero barbero,
            LocalDate fecha
    );

    List<VacacionBarbero> obtenerTodas();

    void guardar(VacacionBarbero vacaciones);

    void eliminar(Long id);
}
