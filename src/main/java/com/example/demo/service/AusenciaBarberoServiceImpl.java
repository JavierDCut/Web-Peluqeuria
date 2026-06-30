package com.example.demo.service;


import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.AusenciaBarbero;
import com.example.demo.model.Barbero;
import com.example.demo.repository.AusenciaBarberoRepository;

import lombok.AllArgsConstructor;


@Service
@AllArgsConstructor
public class AusenciaBarberoServiceImpl 
        implements AusenciaBarberoService {


    private final AusenciaBarberoRepository repository;



    @Override
    public List<AusenciaBarbero> obtenerTodas() {

        return repository.findAll();

    }



    @Override
    public List<AusenciaBarbero> obtenerPorBarbero(
            Barbero barbero) {


        return repository.findByBarbero(barbero);

    }



    @Override
    public boolean noTrabajaEseDia(
            Barbero barbero,
            LocalDate fecha) {


        return repository
                .existsByBarberoAndFecha(
                        barbero,
                        fecha
                );

    }



    @Override
    public void guardar(
            AusenciaBarbero ausencia) {


        repository.save(ausencia);

    }



    @Override
    public void eliminar(
            Long id) {


        repository.deleteById(id);

    }


}