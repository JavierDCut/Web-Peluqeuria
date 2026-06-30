package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import com.example.demo.model.AusenciaBarbero;
import com.example.demo.model.Barbero;


public interface AusenciaBarberoService {


    List<AusenciaBarbero> obtenerTodas();


    List<AusenciaBarbero> obtenerPorBarbero(
            Barbero barbero
    );


    boolean noTrabajaEseDia(
            Barbero barbero,
            LocalDate fecha
    );


    void guardar(
            AusenciaBarbero ausencia
    );


    void eliminar(
            Long id
    );


}
