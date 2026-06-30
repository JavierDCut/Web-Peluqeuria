package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Barbero;
import com.example.demo.model.VacacionBarbero;
import com.example.demo.repository.VacacionBarberoRepository;

import lombok.AllArgsConstructor;


@Service
@AllArgsConstructor
public class VacacionBarberoServiceImpl 
        implements VacacionBarberoService {


    private final VacacionBarberoRepository repository;



    @Override
    public boolean estaDeVacaciones(
            Barbero barbero,
            LocalDate fecha) {


        return repository
                .existsByBarberoAndFechaInicioLessThanEqualAndFechaFinGreaterThanEqual(
                        barbero,
                        fecha,
                        fecha
                );
    }
    @Override
public List<VacacionBarbero> obtenerTodas() {

    return repository.findAll();

}


@Override
public void guardar(VacacionBarbero vacaciones) {

    repository.save(vacaciones);

}


@Override
public void eliminar(Long id) {

    repository.deleteById(id);

}
}