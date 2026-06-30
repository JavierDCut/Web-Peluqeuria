package com.example.demo.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Barbero;
import com.example.demo.model.VacacionBarbero;


public interface VacacionBarberoRepository 
        extends JpaRepository<VacacionBarbero, Long> {


    List<VacacionBarbero> findByBarbero(Barbero barbero);


    boolean existsByBarberoAndFechaInicioLessThanEqualAndFechaFinGreaterThanEqual(
            Barbero barbero,
            LocalDate fecha,
            LocalDate fecha2
    );

}
