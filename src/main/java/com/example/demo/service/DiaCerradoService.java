package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import com.example.demo.model.DiaCerrado;


public interface DiaCerradoService {


    boolean estaCerrado(LocalDate fecha);


    List<DiaCerrado> obtenerTodos();


    void guardar(DiaCerrado dia);


    void eliminar(Long id);

}
