package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.DiaCerrado;
import com.example.demo.repository.DiaCerradoRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DiaCerradoServiceImpl implements DiaCerradoService {


    private final DiaCerradoRepository repository;


    @Override
    public boolean estaCerrado(LocalDate fecha) {

        return repository.existsByFecha(fecha);

    }


    @Override
    public List<DiaCerrado> obtenerTodos() {

        return repository.findAll();

    }


    @Override
    public void guardar(DiaCerrado dia) {

        repository.save(dia);

    }


    @Override
    public void eliminar(Long id) {

        repository.deleteById(id);

    }

}