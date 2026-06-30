package com.example.demo.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.AusenciaBarbero;
import com.example.demo.model.Barbero;


public interface AusenciaBarberoRepository 
        extends JpaRepository<AusenciaBarbero, Long> {


    List<AusenciaBarbero> findByBarbero(Barbero barbero);


    boolean existsByBarberoAndFecha(
            Barbero barbero,
            LocalDate fecha
    );


}