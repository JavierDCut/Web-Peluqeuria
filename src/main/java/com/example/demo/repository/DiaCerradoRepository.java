package com.example.demo.repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.DiaCerrado;


public interface DiaCerradoRepository 
        extends JpaRepository<DiaCerrado, Long> {


    boolean existsByFecha(LocalDate fecha);

}