package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Barbero;
import com.example.demo.repository.BarberoRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class BarberoServiceImpl implements BarberoService {

    private final BarberoRepository barberoRepository;

    @Override
    public List<Barbero> obtenerTodos() {
        return barberoRepository.findAll();
    }

    @Override
    public List<Barbero> obtenerActivos() {
        return barberoRepository.findByActivoTrue();
    }

    @Override
    public Barbero obtenerPorId(Long id) {

        return barberoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Barbero no encontrado"));

    }

}
